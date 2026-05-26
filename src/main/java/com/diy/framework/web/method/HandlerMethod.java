package com.diy.framework.web.method;

import com.diy.framework.web.mvc.view.ModelAndView;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HandlerMethod {

    private final Object bean;
    private final Method method;

    public HandlerMethod(Object bean, Method method) {
        this.bean = bean;
        this.method = method;
    }

    public ModelAndView handle(HttpServletRequest req, HttpServletResponse res) throws Exception {
        try {
            method.setAccessible(true);

            Object[] parameters = Arrays.stream(method.getParameterTypes())
                    .map(parameterType -> {
                        if (ServletRequest.class.isAssignableFrom(parameterType)) return req;
                        else if (ServletResponse.class.isAssignableFrom(parameterType)) return res;

                        throw new RuntimeException("Not supported Parameter Type: " + parameterType);
                    }).toArray();

            Object view = this.method.invoke(bean, parameters);

            Map<String, Object> model = new HashMap<>();

            req.getAttributeNames().asIterator().forEachRemaining(name -> {
                Object value = req.getAttribute(name);
                model.put(name, value);
            });

            return new ModelAndView(view.toString(), model);
        } catch (Exception e) {
            throw e;
        } finally {
            method.setAccessible(false);
        }
    }
}

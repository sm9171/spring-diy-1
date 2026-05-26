package com.diy.framework.web.method;

import com.diy.framework.web.mvc.annotation.RequestMethod;

import java.util.Set;

public class RequestMappingInfo {
    private final String name;
    private final RequestMethodsRequestCondition methodsCondition;

    public RequestMappingInfo(String name, RequestMethodsRequestCondition methodsCondition) {
        this.name = name;
        this.methodsCondition = methodsCondition;
    }

    public boolean isMatch(String url, RequestMethod method) {
        return (url.equals(this.name)) && isMethodMatch(method);
    }

    private boolean isMethodMatch(RequestMethod method) {
        Set<RequestMethod> methods = this.methodsCondition.getMethods();

        if (methods.isEmpty()) {
            return true;
        }

        return methods.contains(method);
    }
}

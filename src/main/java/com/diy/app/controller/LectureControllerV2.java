package com.diy.app.controller;

import com.diy.app.model.Lecture;
import com.diy.app.service.LectureService;
import com.diy.framework.context.annotation.Controller;
import com.diy.framework.web.mvc.annotation.RequestMapping;
import com.diy.framework.web.mvc.annotation.RequestMethod;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Controller
public class LectureControllerV2 {

    private final LectureService lectureService;

    public LectureControllerV2(final LectureService lectureService) {
        this.lectureService = lectureService;
    }

    @RequestMapping(value = "/lectures", methods = {RequestMethod.POST})
    private String createLecture(final HttpServletRequest req) throws IOException {
        final byte[] bodyBytes = req.getInputStream().readAllBytes();
        final String body = new String(bodyBytes, StandardCharsets.UTF_8);


        final Lecture lecture = new ObjectMapper().readValue(body, Lecture.class);

        return "redirect:/lectures";
    }

    @RequestMapping(value = "/lectures", methods = {RequestMethod.GET})
    private String getLectures() {
        return "lecture-list";
    }
}

package com.bitesharing.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorViewResolver;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Component
public class SpaFallbackErrorViewResolver implements ErrorViewResolver {

    @Override
    public ModelAndView resolveErrorView(HttpServletRequest request, HttpStatus status, Map<String, Object> model) {
        String path = request.getRequestURI();
        if (status == HttpStatus.NOT_FOUND
                && !path.startsWith("/api/")
                && !path.startsWith("/ws/")
                && !path.startsWith("/favicon.ico")
                && !path.startsWith("/robots.txt")
                && !path.contains(".")) {
            return new ModelAndView("forward:/index.html", model);
        }
        return null;
    }
}

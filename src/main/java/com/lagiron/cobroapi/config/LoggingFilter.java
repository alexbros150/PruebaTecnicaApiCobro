package com.lagiron.cobroapi.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Slf4j
@Component
public class LoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        String method = request.getMethod();
        String uri = request.getRequestURI();
        String query = request.getQueryString();

        log.info("➡️ Request: {} {}{}", method, uri, query != null ? "?" + query : "");

        filterChain.doFilter(request, response);

        long duration = System.currentTimeMillis() - start;

        int status = response.getStatus();

        log.info("⬅️ Response: {} {} - Status: {} - Time: {} ms",
                method, uri, status, duration);
    }
}
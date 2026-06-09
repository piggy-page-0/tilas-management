package com.example.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
//@WebFilter("/*")
//public class DemoFilter implements Filter {
//
//    private static final Logger log = LoggerFactory.getLogger(DemoFilter.class);
//
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
//        log.info("初始化过滤器");
//    }
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//        log.info("执行过滤器");
//        filterChain.doFilter(servletRequest,servletResponse);
//    }
//
//    @Override
//    public void destroy() {
//        log.info("销毁过滤器");
//    }
//}

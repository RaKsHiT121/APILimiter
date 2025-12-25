package com.springProject.rateLimiter.security;

import com.springProject.rateLimiter.model.CustomUserdetails;
import com.springProject.rateLimiter.model.RateResponse;
import com.springProject.rateLimiter.service.RateLimitService;
import jakarta.annotation.Nullable;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;

@Component
@RequiredArgsConstructor
public class RateLimiterFilter extends OncePerRequestFilter {

   final RateLimitService rateLimitService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        if (request.getServletPath().startsWith("/public/")) {
//            filterChain.doFilter(request, response);
//            return;
//        }

          @Nullable Authentication auth=SecurityContextHolder.getContext().getAuthentication();
            String key;
//          if(auth==null|| !auth.isAuthenticated()){
//              response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//              response.getWriter().write("Authenticate yourself first then only u are allowed");
//              return ;
//          }
        if(auth!=null && auth.isAuthenticated()) {
            CustomUserdetails customUserdetails = (CustomUserdetails) auth.getPrincipal();

            long userId = customUserdetails.getUserId();
            key = "USER_" + userId;
        }
        else {
            key="IP_"+request.getRemoteAddr();
        }
            try {
                RateResponse rateResponse = rateLimitService.isAllowedToAccess(key);
                if (!rateResponse.isResult()) {

                    response.setStatus(429);
                    response.getWriter().write("Too Many Request  try after " + rateResponse.getRetryTime());
                    return;
                }

                filterChain.doFilter(request,response);
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("Internal server error");
                e.printStackTrace();
            }

    }
}

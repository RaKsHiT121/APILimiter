package com.springProject.rateLimiter.security;

import com.springProject.rateLimiter.model.CustomUserdetails;
import com.springProject.rateLimiter.model.User;
import com.springProject.rateLimiter.repository.UserRepository;
import com.springProject.rateLimiter.service.CustomUserDetailsService;
import com.springProject.rateLimiter.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    //@Autowired

    final JwtUtil jwtUtil;

    //@Autowired
    final UserRepository userRepository;

//    @Autowired
    final CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("JWT FILTER HIT: " + request.getServletPath());

//        if (request.getServletPath().startsWith("/public/")) {
//            filterChain.doFilter(request, response);
//            return;
//        }

        String header=request.getHeader("Authorization");

        String username=null;
        String jwt=null;
//        if (header == null || !header.startsWith("Bearer ")) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("You are not authenticated");
//            return;
//        }
        if(header!=null && header.startsWith("Bearer ")) {
            jwt = header.substring(7);

            try {
                username = jwtUtil.extractUsername(jwt);


                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    var userdetails = customUserDetailsService.loadUserByUsername(username);

                    if (jwtUtil.validateToken(jwt, userdetails)) {
                        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userdetails, null, userdetails.getAuthorities());
                        SecurityContextHolder.getContext().setAuthentication(auth);
                    }
//                    else {
//                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                        response.getWriter().write("You are not authenticated");
//                    }
                }
            } catch (Exception e) {
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        response.getWriter().write(e.getMessage());
                System.out.println("Unable to extract jwt " + e.getMessage());
                return ;
            }

        }
//        if(username!=null&& SecurityContextHolder.getContext().getAuthentication()==null){
//           User user=userRepository.findByUsername(username).orElseThrow();
//
//
//                UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());
//                SecurityContextHolder.getContext().setAuthentication(auth);
//
//        }


        filterChain.doFilter(request,response);
    }
}

package com.pgplatform.backend.security;


import java.io.IOException;

import java.util.List;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.pgplatform.backend.auth.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    @Autowired
    private JwtService jwtService;


    @Autowired
    private UserRepository userRepository;



    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {



        String authHeader =
                request.getHeader("Authorization");


        String token = null;
        String email = null;



        if(authHeader != null && authHeader.startsWith("Bearer ")) {

            token = authHeader.substring(7);

            email = jwtService.extractEmail(token);

        }



        if(email != null &&
                SecurityContextHolder.getContext()
                .getAuthentication() == null) {



            var user =
                    userRepository.findByEmail(email)
                    .orElse(null);



            if(user != null &&
                    jwtService.validateToken(token)) {


            	UsernamePasswordAuthenticationToken authentication =
            	        new UsernamePasswordAuthenticationToken(
            	                email,
            	                null,
            	                List.of(
            	                    new SimpleGrantedAuthority(
            	                        "ROLE_" + user.getRole()
            	                    )
            	                )
            	        );


                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                        .buildDetails(request)
                );


                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
                System.out.println("JWT USER : " + email);

            }

        }



        filterChain.doFilter(request,response);

    }

}
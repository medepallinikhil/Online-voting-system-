package com.example.online_voting_system.util;

import com.example.online_voting_system.Exception_handling.UserNotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JWtFilter extends OncePerRequestFilter {

    private JWtUtil jWtUtil;

    public JWtFilter(JWtUtil jWtUtil) {
        this.jWtUtil = jWtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/auth/login")||path.startsWith("/results/")||path.startsWith("/register/")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            try {

                String email = jWtUtil.extractEmail(token);

                if(email != null && jWtUtil.validateToken(token,email)){
                    String role = jWtUtil.extractRole(token);
                    if(role == null){
                        System.out.println("ROLE NOT FOUND IN TOKEN");
                        filterChain.doFilter(request, response);
                        return;
                    }
                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(email,null, List.of(new SimpleGrantedAuthority(role)));

                    SecurityContextHolder.getContext().setAuthentication(auth);


                }

            }
            catch(Exception e){
                System.out.println("JWT ERROR: " + e.getMessage());
                filterChain.doFilter(request, response);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

}

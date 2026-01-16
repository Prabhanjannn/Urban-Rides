package com.MySpringProject.BlaBlaCar.config;

import com.MySpringProject.BlaBlaCar.security.JwtAuthenticationFilter;
import com.MySpringProject.BlaBlaCar.security.OAuth2SuccessHandler;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler; // ✅ declare

    // ✅ inject both filters in constructor
    public SecurityConfig(JwtAuthenticationFilter jwtFilter,
                          OAuth2SuccessHandler oAuth2SuccessHandler) {
        this.jwtFilter = jwtFilter;
        this.oAuth2SuccessHandler = oAuth2SuccessHandler;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors().and()
            .csrf(csrf -> csrf.disable())
            .sessionManagement(sess ->
                sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers("/auth/**", "/oauth2/**", "/login/**").permitAll()

                .requestMatchers(HttpMethod.POST, "/driver-profiles").hasRole("DRIVER")
                .requestMatchers(HttpMethod.GET, "/driver-profiles/me").hasRole("DRIVER")
                .requestMatchers(HttpMethod.GET, "/driver-profiles").hasAnyRole("ADMIN","PASSENGER")
                .requestMatchers(HttpMethod.DELETE, "/driver-profiles/**").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/rides/*/passengers").hasRole("DRIVER")
                .requestMatchers(HttpMethod.GET, "/rides/**").hasAnyRole("ADMIN","DRIVER","PASSENGER")
                .requestMatchers(HttpMethod.POST, "/rides").hasRole("DRIVER")
                .requestMatchers(HttpMethod.DELETE, "/rides/**").hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT, "/bookings/*/confirm").hasRole("DRIVER")
                .requestMatchers(HttpMethod.PUT, "/bookings/*/reject").hasRole("DRIVER")
                .requestMatchers(HttpMethod.GET, "/bookings/ride/*").hasRole("DRIVER")
                .requestMatchers(HttpMethod.GET, "/bookings/my-rides").hasRole("PASSENGER")
                .requestMatchers(HttpMethod.POST, "/bookings").hasRole("PASSENGER")
                .requestMatchers(HttpMethod.GET, "/bookings/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/bookings/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            // ✅ use custom success handler instead of defaultSuccessUrl
            .oauth2Login(oauth -> oauth
                .successHandler(oAuth2SuccessHandler)
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}

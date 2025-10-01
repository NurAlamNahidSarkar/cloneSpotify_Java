package com.example.muzik.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


@Configuration
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers("/css/**", "/images/**", "/vendors/**", "/js/**").permitAll()
                        .requestMatchers("/loginPage","/registrationPage","/userDashboard","/adminDashboard").permitAll()
                        .requestMatchers("/user/**").hasRole("USER")
                        .requestMatchers("/admin/**").hasRole("ADMIN") // restrict admin URLs to ADMIN role
                        .anyRequest()
                        .authenticated() // Allow all authenticated users for other routes
                )
                .formLogin(form -> form
                        .loginPage("/loginPage")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .failureUrl("/loginPage?error=true")
                        //.defaultSuccessUrl("/",true) // Redirect to /home on successful login
                        .successHandler(customSuccessHandler())
                )
                .logout(config -> config
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET")) // Enable GET for logout
                        .logoutSuccessUrl("/loginPage?logout=true") // Redirect to login page after logout
                        .invalidateHttpSession(true) // Invalidate session after logout
                        .clearAuthentication(true) // Clear authentication
                        .deleteCookies("JSESSIONID") // Delete session cookie
                        .permitAll()
                )
                .build();
    }

    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return new CustomLoginSuccessHandler();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder(); // Secure password storage
    }

}

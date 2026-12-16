package mk.ukim.finki.wp.lab.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
        return new InMemoryUserDetailsManager(
                User.withUsername("admin")
                        .password(passwordEncoder.encode("admin"))
                        .roles("ADMIN")
                        .build(),

                User.withUsername("john.smith")
                        .password(passwordEncoder.encode("john123"))
                        .roles("INSTRUCTOR")
                        .build(),

                User.withUsername("emily.johnson")
                        .password(passwordEncoder.encode("emily123"))
                        .roles("INSTRUCTOR")
                        .build(),

                User.withUsername("michael.brown")
                        .password(passwordEncoder.encode("michael123"))
                        .roles("INSTRUCTOR")
                        .build(),

                User.withUsername("user1")
                        .password(passwordEncoder.encode("user1"))
                        .roles("USER")
                        .build(),

                User.withUsername("user2")
                        .password(passwordEncoder.encode("user2"))
                        .roles("USER")
                        .build()
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf -> csrf.ignoringRequestMatchers("/h2/**", "/servlet/**"))

                .headers(headers -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                )
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(
                                "/", "/login", "/error",
                                "/access-denied","/css/**"
                        ).permitAll()

                        .requestMatchers(
                                "/workshops/workshop-form", "/workshops/add",
                                "/workshops/workshop-form/*", "/workshops/edit/*"
                        ).hasAnyRole("ADMIN","INSTRUCTOR")

                        .requestMatchers("/workshops/delete/*",
                                "/h2","/h2/**","/servlet/**"
                        ).hasRole("ADMIN")

                        .requestMatchers("/registration","/my-registrations/**","/my-registrations").hasRole("USER")
                        .requestMatchers("/my-workshops/**","/my-workshops").hasRole("INSTRUCTOR")
                        .requestMatchers(HttpMethod.GET, "/workshops").permitAll()
                        .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex.accessDeniedPage("/access-denied"))
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler((request, response, authentication) -> {
                            boolean isInstructor = authentication.getAuthorities().stream()
                                    .anyMatch(a -> a.getAuthority().equals("ROLE_INSTRUCTOR"));

                            response.sendRedirect(isInstructor ? "/my-workshops" : "/workshops");
                        })
                        .failureUrl("/login?error")
                        .permitAll()
                )
                .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );

        return http.build();
    }
}

package mk.ukim.finki.wp.lab.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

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
}

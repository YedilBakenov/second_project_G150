package kz.main.students_app.config;

import kz.main.students_app.model.User;
import kz.main.students_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableMethodSecurity
@EnableWebSecurity
@RequiredArgsConstructor
public class MainConfig {

    private final UserService userService;

    @Bean
    public UserDetailsService userDetailsService(){

        return username -> {
            User user  = userService.getUserByEmail(username);

            if(user==null) throw new UsernameNotFoundException("User Not Found!");
            else return user;
        } ;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security){

        var auth = security.getSharedObject(AuthenticationManagerBuilder.class);

        auth.userDetailsService(userDetailsService()).passwordEncoder(passwordEncoder());

        security.csrf(AbstractHttpConfigurer::disable);

        security.exceptionHandling(e -> e.accessDeniedPage("/" + "forbidden"));

        security.formLogin(fl -> fl.loginProcessingUrl("/auth")
                .usernameParameter("email")
                .passwordParameter("password")
                .loginPage("/sign-in")
                .defaultSuccessUrl("/main", true)
                .failureUrl("/sign-in?error")
        );

        security.logout(lg-> lg.logoutUrl("/log-out").logoutSuccessUrl("/sign-in"));

        return security.build();
    }



}

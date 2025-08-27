package com.example.bankmanagementsystem.Config;

import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.UserRepository;
import com.example.bankmanagementsystem.Service.MyUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ConfigSecurity {



    private final MyUserDetailsService myUserDetailsService;

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(myUserDetailsService);
        p.setPasswordEncoder(new BCryptPasswordEncoder());
        return p;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .and()
                .authenticationProvider(daoAuthenticationProvider())
                .authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/register/customer").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/auth/register/employee").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/account/create").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/getMyAccounts").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/deposit").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/withdraw").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/transfer").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/getOneAccount/{id}")
                .hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                .requestMatchers("/api/v1/account/activate/{id}").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/account/block/{id}").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/customers/register").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/customers/getAll").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/customers/get/{id}").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/customers/update/{id}").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/customers/delete/{id}").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/register").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/getAll").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/get/{id}").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/update/{id}").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/delete/{id}").hasAuthority("ADMIN")
                .anyRequest().authenticated()
                .and()
                .logout().logoutUrl("api/v1/auth/logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .and()
                .httpBasic();

        return http.build();
    }

}

package org.example.cruddemo.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class DemoSecrityConfig{
/*    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){
        UserDetails mohamed= User.builder().
                username("Mohamed").
                password("{noop}mohamed123").
                roles("EMPLOYEE").
                build();
        UserDetails ahmed= User.builder().
                username("Ahmed").
                password("{noop}ahmed123").
                roles("EMPLOYEE","MANAGER").
                build();

        UserDetails rashed= User.builder()
                .username("Rashed").
                password("{noop}rashed123").
                roles("EMPLOYEE","MANAGER","ADMIN").
                build();
        return new InMemoryUserDetailsManager(mohamed,ahmed,rashed);
    }*/
    ///  we dont use inMemoryUserDetailsManager we crate this user in database

    @Bean///  this bean is used to create a UserDetailsManager that will manage user details in the database
    ///  using JdbcUserDetailsManager which is a Spring Security implementation that uses JDBC to store
    public UserDetailsManager userDetailsManager(DataSource dataSource){

           return new JdbcUserDetailsManager(dataSource);

    }
    @Bean///  this bean is used to create a SecurityFilterChain that will be used to configure security for the application
    ///  it will define the security rules for the application, such as which endpoints are secured
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        // You can configure your security filter chain here
        // For example, you can specify which endpoints are secured and which are not
        // You can also configure CSRF protection, CORS, etc.
        httpSecurity.authorizeHttpRequests(configurer->
                        configurer.requestMatchers(HttpMethod.GET,"/api/employee").hasRole("EMPLOYEE")
                                .requestMatchers(HttpMethod.GET,"/api/employee/**").hasRole("EMPLOYEE")
                                .requestMatchers(HttpMethod.POST,"/api/employee").hasRole("MANAGER")
                                .requestMatchers(HttpMethod.PUT,"/api/employee").hasRole("MANAGER")
                                .requestMatchers(HttpMethod.PATCH,"/api/employee/**").hasRole("MANAGER")
                                .requestMatchers(HttpMethod.DELETE,"/api/employee/**").hasRole("ADMIN")

        );
        httpSecurity.httpBasic(Customizer.withDefaults()); // Enable basic authentication
        /// disable Cross Site Request Forgery (CSRF )
        /// in general, not required for stateless REST APIs that use POST, PUT, DELETE and/or PATCH
        httpSecurity.csrf(csrf->csrf.disable());
        return httpSecurity.build();


    }

    /// Note: {noop} is used to indicate that the password is stored in plain text.
    /// In a real application, you should use a password encoder to hash passwords.
    /// For example, you can use BCryptPasswordEncoder or any other encoder.
    /// You can configure a password encoder bean in your security configuration class.
}

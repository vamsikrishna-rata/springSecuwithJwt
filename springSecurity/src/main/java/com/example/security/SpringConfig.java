package com.example.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
//this annotation used to enable method level authentication
public class SpringConfig {
	
	       @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        return http.csrf(customizer -> customizer.disable()).
	                authorizeHttpRequests(request -> request.anyRequest().authenticated()).
	                httpBasic(Customizer.withDefaults()).
	                //.formLogin(Customizer.withDefaults()) .
	                sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).build();
//SessionMangement is used to remove cookie tab in network while inspecting and make the request to stateless priciple

	    }
	 @Bean
	  public UserDetailsService userDetails() {
		 //{noop} is used to encode the password
		  UserDetails user1=User.withUsername("demo").
				  password("{noop}demo@123").roles("USER").build();
		  UserDetails user=User.withUsername("admin").
				  password("{noop}ADMIN").roles("ADMIN").build();
		  return new InMemoryUserDetailsManager(user1,user);
				  
	  }


}

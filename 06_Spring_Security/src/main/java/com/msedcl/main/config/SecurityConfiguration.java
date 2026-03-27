package com.msedcl.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import lombok.extern.slf4j.Slf4j;

import static org.springframework.security.config.Customizer.withDefaults;

@Slf4j
@Configuration
public class SecurityConfiguration {

	@Bean
	SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) {
		log.info("in defaultSecurityFilterChain");
//		http.authorizeHttpRequests((requests) -> requests.anyRequest().permitAll());
		
	//	http.authorizeHttpRequests((requests) -> requests.anyRequest().denyAll());

		http.authorizeHttpRequests((requests) -> requests.requestMatchers("/adminapi").authenticated()
				.requestMatchers("/customerapi","/testingapi/test").permitAll());
				
		http.formLogin(withDefaults());
		http.httpBasic(withDefaults());
		
		return http.build();
	}
}

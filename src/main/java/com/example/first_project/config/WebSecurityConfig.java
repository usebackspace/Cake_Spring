package com.example.first_project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.first_project.repository.UserRepository;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	private final UserRepository userRepository;

	public WebSecurityConfig(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests((requests) -> requests
						.requestMatchers("/", "/products", "/signUp", "/TermsAndCondition", "/ProductDescription/{id}",
								"/AddToCart", "/About", "/contact", "/payment", "/OrderSucess","/viewcart")
						.permitAll()
						.requestMatchers("/Blackforest", "/Blueberry", "/Butterscotch", "/Coffee", "/Cheese","/Designercake")
						.permitAll()
						.requestMatchers("/css/**", "/js/**", "/images/**", "/videos/**").permitAll()
						.requestMatchers("/admin/**").hasRole("ADMIN")
						.anyRequest().authenticated())
				.formLogin((form) -> form
						.loginPage("/login")
						.permitAll())

				.exceptionHandling(ex -> ex
						.accessDeniedHandler((request, response, exception) -> {
							response.sendRedirect("/login"); // ✅ NO MORE WHITELABEL
						}))

				.logout(logout -> logout
						.logoutUrl("/logout") // ✅ ENABLES /logout
						.logoutSuccessUrl("/login?logout") // ✅ Redirect after logout
						.invalidateHttpSession(true)
						.clearAuthentication(true)
						.deleteCookies("JSESSIONID")
						.permitAll());

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsService userDetailsService() {

		return username -> userRepository.findByUsername(username)
				.map(user -> org.springframework.security.core.userdetails.User.builder()
						.username(user.getUsername())
						.password(user.getPassword()) // already encoded
						.roles(user.getRole())
						.build())
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

	}
}
package io.github.anantharajuc.sbtest.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter
{
	@Override
	protected void configure(HttpSecurity http) throws Exception
	{
		http
			.headers()
				.contentSecurityPolicy("default-src 'self'; script-src 'self' 'unsafe-inline' https://ajax.googleapis.com; style-src 'self' 'unsafe-inline'")
				.and()
				.frameOptions().deny()
				.xssProtection().block(true)
				.and()
				.contentTypeOptions()
				.and()
			.and()
			.authorizeRequests()
				.antMatchers("/", "/index.html", "/css/**", "/js/**", "/images/**", "/favicon.ico").permitAll()
				.antMatchers("/actuator/health", "/actuator/info").permitAll()
				.antMatchers("/actuator/**").authenticated()
				.antMatchers("/api/**").authenticated()
				.antMatchers("/bw/**").authenticated()
				.antMatchers("/view/**").authenticated()
				.antMatchers("/swagger-ui.html", "/swagger-resources/**", "/v2/api-docs", "/webjars/**").authenticated()
				.anyRequest().authenticated()
				.and()
			.httpBasic()
				.and()
			.formLogin()
				.and()
			.csrf()
				.ignoringAntMatchers("/api/**");
	}
}

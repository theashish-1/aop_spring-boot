package com.example.crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class CrudApplication implements CommandLineRunner {

	@Autowired
	DataSource dataSource;

	public static void main(String[] args) {
		SpringApplication.run(CrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		try(Connection connection = dataSource.getConnection()){
			if (connection != null && !connection.isClosed()){
				System.out.println("Data base connect successfully");
			} else {
				System.out.println("some error !!!! ");
			}
		}
		catch (Exception e){
			System.out.println("error while connecting to db " + e.getMessage());
		}
	}


	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				// 1. Disable CSRF to allow POST requests
				.csrf(csrf -> csrf.disable())
				// 2. Allow Basic Auth (using credentials from application.properties)
				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults());

		return http.build();
	}
}
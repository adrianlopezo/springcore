package org.springframework.springcore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	@Bean
	public Message helloWorld() {
		Message message = new Message();
		message.setMessage("Hello World!!!");
		return message;
	}

	@Bean
	public UserService userService() {
		return new UserService();
	}

}

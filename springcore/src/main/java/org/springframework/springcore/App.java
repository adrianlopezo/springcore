package org.springframework.springcore;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App
{
	public static void main( String[] args )
	{
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		Message mensaje = (Message) context.getBean("helloWorld");
		System.out.println(mensaje.getMessage());

		UserService userService = (UserService) context.getBean("userService");
		userService.setName("Singleton scope test Viewnext");
		System.out.println(userService.getName());

		UserService userService1 = context.getBean(UserService.class);
		System.out.println(userService1.getName());

		context.close();
	}
}

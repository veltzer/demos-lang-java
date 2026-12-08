package webservices.helloworld.service;

import jakarta.jws.WebService;

@WebService
public class HelloWorld {
	public String sayHello(String name) {
		return "Hello, " + name;
	}
}

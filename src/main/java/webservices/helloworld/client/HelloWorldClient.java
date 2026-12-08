package webservices.helloworld.client;

import webservices.helloworld.client.proxy.HelloWorld;
import webservices.helloworld.client.proxy.HelloWorldService;

public abstract class HelloWorldClient {
	public static void main(String[] args) {
		HelloWorldService service = new HelloWorldService();
		HelloWorld port = service.getHelloWorldPort();
		String response = port.sayHello("hello");
		System.out.println(response);
	}
}

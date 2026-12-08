package servlets.s12_filtering_sol;

import java.io.IOException;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

@SuppressWarnings("serial")
public class HelloWorldServlet extends GenericServlet {

	public void service(ServletRequest request, ServletResponse response) {
		try {
			response.getOutputStream().println("Hello World");
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}

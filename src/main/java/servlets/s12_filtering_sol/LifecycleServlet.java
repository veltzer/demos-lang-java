package servlets.s12_filtering_sol;

import java.io.IOException;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

@SuppressWarnings("serial")
public class LifecycleServlet extends GenericServlet {

	public LifecycleServlet() {
		super();
		System.out.println("Servlet instance created.");
	}

	public void init() {
		System.out.println("Servlet initialized.");
	}

	public void service(ServletRequest request, ServletResponse response) {
		System.out.println("Servlet handling the request.");
		try {
			response.getOutputStream().println("Hello World");
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public void destroy() {
		System.out.println("Servlet destroyed.");
	}

}

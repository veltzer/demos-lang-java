package servlets.s12_filtering_sol;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

public class SecurityFilter implements Filter {
	private String validUser;

	public void init(FilterConfig cfg) {
		validUser = cfg.getInitParameter("validUser");
		if (validUser == null) {
			Exception e = new ServletException(
					"Must supply a 'validUser' init-param.");
			throw new RuntimeException(e);
		}
	}

	public void doFilter(ServletRequest req, ServletResponse res,
			FilterChain chain) {
		String username = req.getParameter("username");
		if (username != null && username.equals(validUser)) {
			try {
				chain.doFilter(req, res);
			} catch (IOException e) {
				throw new RuntimeException(e);
			} catch (ServletException e) {
				throw new RuntimeException(e);
			}
		} else {
			try {
				HttpServletResponse hres = (HttpServletResponse) res;
				hres.sendError(403, "I don't know you!");
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	public void destroy() {
	}
}

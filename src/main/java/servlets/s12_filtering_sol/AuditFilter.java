package servlets.s12_filtering_sol;

import java.io.IOException;
import java.util.Date;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class AuditFilter implements Filter {
	public void init(FilterConfig cfg) {

	}

	public void doFilter(ServletRequest req, ServletResponse res,
			FilterChain chain) {
		HttpServletRequest httpReq = (HttpServletRequest) req;
		System.out.println(new Date() + " URL:" + httpReq.getRequestURI()
				+ " Remote addr:" + httpReq.getRemoteAddr());
		try {
			chain.doFilter(req, res);
		} catch (IOException e) {
			throw new RuntimeException(e);
		} catch (ServletException e) {
			throw new RuntimeException(e);
		}
	}

	public void destroy() {
	}
}

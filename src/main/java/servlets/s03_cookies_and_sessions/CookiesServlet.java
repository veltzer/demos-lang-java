package servlets.s03_cookies_and_sessions;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class CookiesServlet extends HttpServlet {

	public void doGet(HttpServletRequest request,
			HttpServletResponse response) {
		PrintWriter out;
		try {
			out = response.getWriter();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Cookies Servlet</title>");
		out.println("</head>");
		out.println("<body>");

		// String cName = request.getParameter("cname");
		// String cVal = request.getParameter("cval");
		/*
		 * if (cName != null && cVal != null) { // Enter your code here }
		 */

		/**
		 * Enter your code here
		 */
		out.println("<form action='' method=POST>");
		out.println("Cookie name: <input type=text name=cname><br>");
		out.println("Cookie value: <input type=text name=cval><br>");
		out.println("<input type=submit value=Send cookie>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}

	public void doPost(HttpServletRequest request,
			HttpServletResponse response) {
		doGet(request, response);
	}
}

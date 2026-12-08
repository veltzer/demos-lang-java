package servlets.s03_cookies_and_sessions_sol;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.Cookie;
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

		String cName = request.getParameter("cname");
		String cVal = request.getParameter("cval");
		if (cName != null && cVal != null) {
			if (!cName.equals("") && !cVal.equals("")) {
				Cookie c = new Cookie(cName, cVal);
				response.addCookie(c);
				out.println("A new cookie was sent to the browser.<br>");
			}
		}

		Cookie[] cookies = request.getCookies();
		if (cookies == null) {
			out.println("No cookies received.<br>");
		} else {
			out.println("Cookies received from the browser:<br>");
			for (int i = 0; i < cookies.length; i++) {
				out.println("<b>Cookie number " + (i + 1) + "</b>");
				out.println("<br><b>Name: </b>" + cookies[i].getName()
						+ ", <b>Value: </b>" + cookies[i].getValue() + "<br>");
			}
		}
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

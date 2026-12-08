package servlets.s08_dispatching_sol;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class ControllerServlet extends HttpServlet {
	private static final String CATALOG_PAGE = "/list.jsp";
	private static final String ITEM_PAGE = "/item.jsp";

	public void init() {
		Map<String, Item> itemList = new TreeMap<String, Item>();
		itemList.put("1", new Item("1", "Monitor", 250));
		itemList.put("2", new Item("2", "Hard disk", 79.90));
		itemList.put("3", new Item("3", "Mouse", 19.90));
		itemList.put("4", new Item("4", "Keyboard", 29.90));
		itemList.put("5", new Item("5", "CPU", 145.50));
		itemList.put("6", new Item("6", "Fan", 8.89));
		ServletContext ctx = getServletConfig().getServletContext();
		ctx.setAttribute("items", itemList);
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) {
		String mode = request.getParameter("mode");
		RequestDispatcher rd;
		if (mode.equalsIgnoreCase("cat")) {
			rd = request.getRequestDispatcher(CATALOG_PAGE);
		} else if (mode.equalsIgnoreCase("item")) {
			rd = request.getRequestDispatcher(ITEM_PAGE);
		} else {
			Exception e = new ServletException("Illegal mode");
			throw new RuntimeException(e);
		}
		try {
			rd.forward(request, response);
		} catch (ServletException e) {
			throw new RuntimeException(e);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}

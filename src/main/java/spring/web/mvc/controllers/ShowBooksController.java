package spring.web.mvc.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import spring.web.bookstore.BookStoreAdminDAO;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

public class ShowBooksController implements Controller {

	private BookStoreAdminDAO dao;

	public BookStoreAdminDAO getDao() {
		return dao;
	}

	public void setDao(BookStoreAdminDAO idao) {
		dao = idao;
	}

	public ModelAndView handleRequest(HttpServletRequest httpservletrequest,
			HttpServletResponse httpservletresponse) throws Exception {
		System.out.println("In Controller");
		// ServletContext sc =
		// httpservletrequest.getSession().getServletContext();
		// ApplicationContext ac =
		// WebApplicationContextUtils.getWebApplicationContext(sc);
		//
		// BookStoreAdminDAO dao =
		// (BookStoreAdminDAO)ac.getBean("BookstoreAdminTest2");
		System.out.println("In Controller propagation");
		return new ModelAndView("showbooks", "books", dao.showBooks());
	}
}

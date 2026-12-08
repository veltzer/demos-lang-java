package ejbwl.exercises.solutions.source.bookcmp;

import jakarta.ejb.EJBLocalHome;

public interface BookHome extends EJBLocalHome {
	Book create(String title, String author, double price);

	Book findByPrimaryKey(String bookTitle);
}

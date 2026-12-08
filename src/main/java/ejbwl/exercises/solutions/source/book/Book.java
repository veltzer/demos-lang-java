package ejbwl.exercises.solutions.source.book;

import jakarta.ejb.EJBLocalObject;

public interface Book extends EJBLocalObject {
	String getTitle();

	String getAuthor();

	void setAuthor(String author);

	double getPrice();

	void setPrice(double price);
}

package ejbwl.exercises.solutions.source.bookcmp;

import jakarta.ejb.EJBLocalObject;

public interface Book extends EJBLocalObject {
	String getTitle();

	String getAuthor();

	void setAuthor(String author);

	double getPrice();

	void setPrice(double price);
}

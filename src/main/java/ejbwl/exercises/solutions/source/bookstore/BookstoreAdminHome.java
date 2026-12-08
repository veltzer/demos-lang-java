package ejbwl.exercises.solutions.source.bookstore;

import jakarta.ejb.EJBHome;

public interface BookstoreAdminHome extends EJBHome {
	BookstoreAdmin create();
}

package spring.jdbc3.bookstore;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.springframework.transaction.annotation.Transactional;

/**
 * The bookstore kept in Hibernate. Spring injects the session factory (the
 * sessionFactory property of the bean) and every call works in the session
 * of the current transaction.
 */
@Transactional
public class BookStoreDAO implements BookStoreAdminDAO {

	private SessionFactory sessionFactory;

	public void setSessionFactory(SessionFactory isessionFactory) {
		sessionFactory = isessionFactory;
	}

	private Session session() {
		return sessionFactory.getCurrentSession();
	}

	public void addNewBook(Book book) {
		session().persist(book);
	}

	public List<Book> showBooks() {
		return session().createQuery("from Book", Book.class).getResultList();
	}

	public List<Book> showBooksBellow(double price) {
		return session()
				.createQuery("from Book as b where b.price < :price", Book.class)
				.setParameter("price", price).getResultList();
	}
}

package spring.jdbc2.bookstore;

import java.util.List;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.springframework.transaction.annotation.Transactional;

/**
 * The bookstore kept in Hibernate. Spring injects the session factory (the
 * sessionFactory property of the bean) and every call works in the session
 * of the current transaction.
 */
@Transactional
public class BookStoreDAOHibernateImpl implements BookStoreAdminDAO {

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
		CriteriaBuilder builder = session().getCriteriaBuilder();
		CriteriaQuery<Book> criteria = builder.createQuery(Book.class);
		Root<Book> book = criteria.from(Book.class);
		criteria.select(book).where(builder.lt(book.get("price"), price));
		return session().createQuery(criteria).getResultList();
	}

	public void addCustomer(Customer customer) {
		session().persist(customer);
	}

	public List<Customer> showCustomers() {
		return session().createQuery("from Customer", Customer.class)
				.getResultList();
	}

	public List<Customer> showCustomersByName(String name) {
		return session()
				.createQuery("from Customer as c where c.name = :name",
						Customer.class)
				.setParameter("name", name).getResultList();
	}

	public void updateBook(Book book) {
		System.out.println("Updating Book");
		session().merge(book);
	}
}

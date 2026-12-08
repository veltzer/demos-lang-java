package spring.jdbc2.bookstore;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class BookstoreAdminJDBCImpl implements BookStoreAdminDAO {

	private JdbcTemplate jdbcTemplate;

	/**
	 * Spring injects the data source (the dataSource property of the bean);
	 * every query runs through a JdbcTemplate over it.
	 */
	public void setDataSource(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}

	private JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void addNewBook(Book book) {
		Object[] params = new Object[3];
		params[0] = book.getTitle();
		params[1] = book.getAuthor();
		params[2] = book.getPrice();
		getJdbcTemplate().update("insert into BOOKS values(?,?,?)", params);
	}

	public List<Book> showBooks() {
		return getJdbcTemplate().query("SELECT * from BOOKS",
				new RowMapper<Book>() {
					public Book mapRow(ResultSet rs, int num)
							throws SQLException {
						String title = rs.getString("title");
						String author = rs.getString("author");
						double price = rs.getDouble("price");
						return new Book(title, author, price);
					}
				});

	}

	public List<Book> showBooksBellow(double price) {
		return getJdbcTemplate().query("SELECT * from BOOKS where price < ?",
				new RowMapper<Book>() {
					public Book mapRow(ResultSet rs, int num)
							throws SQLException {
						String title = rs.getString("title");
						String author = rs.getString("author");
						double price = rs.getDouble("price");
						return new Book(title, author, price);
					}
				}, price);
	}

	public void addCustomer(Customer customer) {
		Object[] params = new Object[4];
		params[0] = customer.getId();
		params[1] = customer.getName();
		params[2] = customer.getEmail();
		params[3] = customer.getAddress();
		getJdbcTemplate().update("insert into CUSTOMERS values(?,?,?,?)",
				params);

	}

	public List<Customer> showCustomers() {
		return getJdbcTemplate().query("SELECT * from CUSTOMERS",
				new RowMapper<Customer>() {
					public Customer mapRow(ResultSet rs, int num)
							throws SQLException {
						String id = rs.getString("ID");
						String name = rs.getString("NAME");
						String email = rs.getString("EMAIL");
						String address = rs.getString("ADDRESS");
						return new Customer(id, name, email, address);
					}
				});
	}

	public List<Customer> showCustomersByName(String name) {
		return getJdbcTemplate().query("SELECT * from CUSTOMERS where name = ?",
				new RowMapper<Customer>() {
			public Customer mapRow(ResultSet rs, int num) throws SQLException {
				String id = rs.getString("ID");
				String name = rs.getString("NAME");
				String email = rs.getString("EMAIL");
				String address = rs.getString("ADDRESS");
				return new Customer(id, name, email, address);
			}
		}, name);
	}

	public void updateBook(Book book) {
		System.out.println("Updating Book");
		getJdbcTemplate().update(
				"update Books set title = ?, author = ?, price = ? where title = ?",
				new Object[] {
						book.getTitle(), book.getAuthor(), book.getPrice(),
						book.getTitle()
		});

	}

}

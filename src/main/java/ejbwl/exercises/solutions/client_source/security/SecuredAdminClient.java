package ejbwl.exercises.solutions.client_source.security;

import java.util.concurrent.Callable;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import javax.naming.InitialContext;
import javax.rmi.PortableRemoteObject;
import javax.security.auth.Subject;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

import ejbwl.exercises.solutions.source.bookstore.BookstoreAdmin;
import ejbwl.exercises.solutions.source.bookstore.BookstoreAdminHome;
import ejbwl.exercises.solutions.source.dtos.CustomerDTO;
import java.rmi.RemoteException;
import jakarta.ejb.CreateException;
import jakarta.ejb.RemoveException;
import javax.naming.NamingException;

public abstract class SecuredAdminClient {

	public static void main(String[] args) {
		// String username = null;
		// String password = null;
		// String url = "t3://localhost:7001";

		// Define the location of the configuration file
		Properties props = System.getProperties();
		props.put("java.security.auth.login.config", "weblogic_jaas.config");

		LoginContext loginContext = null;
		try {
			// Create LoginContext; specify username/password login module
			loginContext = new LoginContext("AdminClient"); // new
															// WeblogicCallbackHandler(username,
															// password, url));
		} catch (SecurityException e) {
			throw new RuntimeException(e);
		} catch (LoginException e) {
			throw new RuntimeException(e);
		}

		/**
		 * Attempt authentication
		 */
		try {
			loginContext.login();
		} catch (LoginException e) {
			System.out.println("Authentication Failed!\n" + e.getMessage());
			System.exit(-1);
		}

		/**
		 * Retrieve authenticated subject, perform AdminClientAction as Subject
		 */
		Subject subject = loginContext.getSubject();
		System.out.println(
				subject.getPrincipals() + " has logged in successfully.");

		AdminClientAction adminAction = new AdminClientAction();
		Subject.callAs(subject, adminAction);

	}

	/**
	 * Inner class representing the action run as the subject
	 */
	private static class AdminClientAction implements Callable<Object> {
		public Object call() {
			try {
				callBookstoreAdmin();
			} catch (NamingException | RemoteException | CreateException | RemoveException e) {
				throw new RuntimeException(e);
			}
			return null;
		}

		public void callBookstoreAdmin()
				throws NamingException, RemoteException, CreateException, RemoveException {
			// Lookup:
			InitialContext ictx = new InitialContext();
			Object obj = ictx.lookup("ejb/admin/BookstoreAdminHome");
			BookstoreAdminHome adminHome = (BookstoreAdminHome) PortableRemoteObject
					.narrow(obj, BookstoreAdminHome.class);
			BookstoreAdmin admin = adminHome.create();

			// view all customers:
			System.out.println("All registered customers:");
			List<CustomerDTO> customers = admin.showCustomers();
			for (Iterator<CustomerDTO> it = customers.iterator(); it
					.hasNext();) {
				CustomerDTO customer = it.next();
				System.out.println(customer);
			}

			// release resources:
			admin.remove();
		}
	}
}

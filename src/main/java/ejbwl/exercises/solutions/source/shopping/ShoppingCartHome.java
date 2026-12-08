package ejbwl.exercises.solutions.source.shopping;

import jakarta.ejb.EJBHome;

public interface ShoppingCartHome extends EJBHome {
	ShoppingCart create(String customerId);
}

package ejbwl.exercises.solutions.source.hello;

import jakarta.ejb.EJBHome;

public interface GreetHome extends EJBHome {
	Greet create();
}

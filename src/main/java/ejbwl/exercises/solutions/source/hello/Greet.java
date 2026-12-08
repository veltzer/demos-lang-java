package ejbwl.exercises.solutions.source.hello;

import jakarta.ejb.EJBObject;

public interface Greet extends EJBObject {
	String getHelloMessage(String name);
}

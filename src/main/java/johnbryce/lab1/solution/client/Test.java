package johnbryce.lab1.solution.client;

import java.lang.reflect.InvocationTargetException;

public abstract class Test {

	public static void main(String[] args) {
		RemoteClassLoader loader = new RemoteClassLoader("127.0.0.1", 5555);
		try {
			loader.loadClass("RemoteClass").getDeclaredConstructor().newInstance();
		} catch (ClassNotFoundException | InstantiationException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			throw new RuntimeException(e);
		}
	}
}

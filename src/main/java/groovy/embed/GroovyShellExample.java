package groovy.embed;

import groovy.lang.Binding;
import groovy.lang.GroovyShell;

public abstract class GroovyShellExample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// call Groovy expressions from Java code
		Binding binding = new Binding();
		binding.setVariable("foo", Integer.valueOf(2));
		GroovyShell shell = new GroovyShell(binding);

		Object value = shell
				.evaluate("println 'Hello World!'; x = 123; return foo * 10");
		assert value.equals(Integer.valueOf(20));
		Integer x = (Integer) binding.getVariable("x");
		assert binding.getVariable("x").equals(Integer.valueOf(123));
		System.out.println(x);
	}

}

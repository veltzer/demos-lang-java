package javafive.varargs_boxing.tests;

import javafive.varargs_boxing.PerformaceTest;

public class ToStringInteger extends PerformaceTest {
	private Integer i;

	public void init() {
		i = 0;
	}

	public void cycle() {
		i.toString();
	}

	public void done() {
	}
}

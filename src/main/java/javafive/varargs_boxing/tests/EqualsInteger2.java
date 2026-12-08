package javafive.varargs_boxing.tests;

import javafive.varargs_boxing.PerformaceTest;

public class EqualsInteger2 extends PerformaceTest {
	private Integer i;

	public void init() {
		i = 0;
	}

	public void cycle() {
		i.equals(256);
	}

	public void done() {
	}
}

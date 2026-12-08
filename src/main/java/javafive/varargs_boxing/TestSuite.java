package javafive.varargs_boxing;

import javafive.varargs_boxing.tests.AddInteger;
import javafive.varargs_boxing.tests.AddPrimitive;
import javafive.varargs_boxing.tests.Empty;
import javafive.varargs_boxing.tests.EqualsInteger;
import javafive.varargs_boxing.tests.EqualsInteger2;
import javafive.varargs_boxing.tests.EqualsPrimitive;
import javafive.varargs_boxing.tests.ToStringInteger;
import javafive.varargs_boxing.tests.ToStringPrimitive;

public class TestSuite {

	public void execute(Test... tests) {
		for (int i = 0; i < tests.length; i++) {
			tests[i].run();
		}
	}

	public static void main(String... argv) {
		TestSuite suite = new TestSuite();
		suite.execute(new Empty(), new AddInteger(), new AddPrimitive(),
				new EqualsInteger(), new EqualsInteger2(),
				new EqualsPrimitive(), new ToStringInteger(),
				new ToStringPrimitive());

	}
}

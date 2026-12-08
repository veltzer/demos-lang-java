package spring.tests.abstractclassproblem;

import org.springframework.context.ConfigurableApplicationContext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public abstract class Main {

	public static void main(String[] args) {
		ApplicationContext bf = new ClassPathXmlApplicationContext("spring/tests/abstractclassproblem/beans.xml");
		MyAbstractClass mac = (MyAbstractClass) bf.getBean("absTest");
		System.out.println(mac.lookupMethod());
		mac.neverImplemented();
		((ConfigurableApplicationContext) bf).close();
	}

}

package spring.aop.test;

import spring.aop.introducers.Summable;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

import spring.aop.domain.ListHolder;

public abstract class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// A bare bean factory, unlike an application context, does not
		// register the BeanPostProcessors it defines: the auto proxy creator
		// is added by hand. (This was XmlBeanFactory, gone since Spring 6.)
		DefaultListableBeanFactory context = new DefaultListableBeanFactory();
		new XmlBeanDefinitionReader(context).loadBeanDefinitions(
				"spring/aop/resources/beans.xml");
		BeanPostProcessor advisor = (BeanPostProcessor) context
				.getBean("authoproxier");
		context.addBeanPostProcessor(advisor);
		ListHolder lh = (ListHolder) context.getBean("ListHolderArray");
		lh.iterate();
		System.out.println(((Summable) lh).getSum());
		lh = (ListHolder) context.getBean("ListHolderLinkedList");
		lh.iterate();
		lh.iterate();
		lh.iterate();
		lh.iterate();
		System.out.println(((Summable) lh).getSum());
		System.out.println(((Summable) lh).getSum());
		context.destroySingletons();
	}

}

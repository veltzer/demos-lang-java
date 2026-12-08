package spring.beanfactory_b.test;

import java.util.List;

import spring.beanfactory_b.sorter.Item;
import spring.beanfactory_b.sorter.Sorted;
import spring.beanfactory_b.sorter.Sorter;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public abstract class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		BeanFactory bf = new ClassPathXmlApplicationContext("spring/beanfactory_b/resources/beans.xml");
		Sorter sorter = (Sorter) bf.getBean("sorter");
		Sorted sorted = (Sorted) sorter;
		System.out.println("Sorted: " + sorted.isSorted());
		sorter.sort();
		System.out.println("Sorted: " + sorted.isSorted());
		List<Item> sortedItems = sorter.getItems();
		double y = 0;
		for (Item item : sortedItems) {
			y += item.getPrice();
			// System.out.println(item);
		}
		System.out.println(y);
		((AbstractApplicationContext) bf).close();

	}

}

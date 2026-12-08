package spring.ex1_b.test;

import java.util.List;

import spring.ex1_b.sorter.Item;
import spring.ex1_b.sorter.Sorted;
import spring.ex1_b.sorter.Sorter;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public abstract class OneWayMain {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
		BeanFactory bf = new ClassPathXmlApplicationContext("spring/ex1_b/beans.xml");
		Sorter sorter = (Sorter) bf.getBean("sorter");
		Sorted sorted = (Sorted) sorter;
		System.out.println("Sorted: " + sorted.isSorted());
		sorter.sort();

		Thread.sleep(1000);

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

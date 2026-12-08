package spring.ex1.test;

import java.util.List;

import spring.ex1.sorter.Item;
import spring.ex1.sorter.Sorted;
import spring.ex1.sorter.Sorter;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public abstract class Main {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
		BeanFactory bf = new ClassPathXmlApplicationContext("spring/ex1/beans.xml");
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
		Thread.sleep(210000);
		((AbstractApplicationContext) bf).close();
	}

}

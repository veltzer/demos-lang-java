package spring.beanfactory.sorter.impl;

import org.springframework.beans.factory.FactoryBean;

import spring.beanfactory.sorter.Item;
import spring.beanfactory.sorter.ItemFactory;

public class ItemFactoryImpl implements FactoryBean<Object>, ItemFactory {

	private int counter = 0;

	public Object getObject() throws Exception {
		return createItem();
	}

	public Class<Item> getObjectType() {
		return Item.class;
	}

	public boolean isSingleton() {
		return false;
	}

	public Item createItem() {

		return new Item("Item" + (counter++), 100 * Math.random());
	}
}

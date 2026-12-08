package spring.ex1_b.sorter.impl.old;

import spring.ex1_b.sorter.Item;
import spring.ex1_b.sorter.ItemFactory;

public class ItemFactoryImpl implements ItemFactory {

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

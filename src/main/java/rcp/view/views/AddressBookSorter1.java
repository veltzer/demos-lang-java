package rcp.view.views;

import org.eclipse.jface.viewers.ViewerComparator;

import rcp.view.views.model.Company;
import rcp.view.views.model.Person;

public class AddressBookSorter1 extends ViewerComparator {
	public int category(Object obj) {
		if (obj instanceof Person) {
			return 0;
		}
		if (obj instanceof Company) {
			return 1;
		}

		// should never happen...
		return 2;
	}
}

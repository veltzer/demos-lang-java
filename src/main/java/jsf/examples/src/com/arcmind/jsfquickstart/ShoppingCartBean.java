package jsf.examples.src.com.arcmind.jsfquickstart;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

import jakarta.faces.context.FacesContext;

@Named("cart")
@SessionScoped
public class ShoppingCartBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private TreeMap<String, CD> itemMap = new TreeMap<>();
	private ArrayList<CD> items = new ArrayList<>();

	public String add() {
		/* Grab the request map from the faces context */
		FacesContext context = FacesContext.getCurrentInstance();
		Map<String, String> map = context.getExternalContext()
				.getRequestParameterMap();

		/* Make sure we don't add the same title twice */
		String title = map.get("title");
		CD cd = itemMap.get(title);
		if (cd != null) {
			return "add";
		}

		/* Grab the aritst and title fields from the request map */
		String artist = map.get("artist");
		float price = Float.parseFloat(map.get("price"));

		/* Create a new CD and add it to the list and map */
		cd = new CD(title, artist, price);
		itemMap.put(cd.getTitle(), cd);
		items.add(cd);

		return "add";
	}

	public String remove() {
		/* Grab the request map from the faces context. */
		FacesContext context = FacesContext.getCurrentInstance();
		Map<String, String> map = context.getExternalContext()
				.getRequestParameterMap();

		/*
		 * Grab the title from the request parameter. Use the title to remove
		 * the CD from the collection and map.
		 */
		String title = map.get("title");
		CD cd = itemMap.get(title);
		itemMap.remove(cd.getTitle());

		itemMap.remove(title);
		items.remove(cd);

		return "remove";
	}

	public Collection<CD> getItems() {
		return items;
	}

}

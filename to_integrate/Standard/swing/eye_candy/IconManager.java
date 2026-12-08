package swing.eye_candy;

import java.util.Map;
import java.util.WeakHashMap;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.net.URL;

public final class IconManager {
	private static IconManager instance = new IconManager();
	private Map<String, Icon> icons = new WeakHashMap<String, Icon>();

	private IconManager() {
	}

	private Icon getIconImpl(String icon) {
		Icon current = icons.get(icon);
		if (current == null) {
			URL url = getClass().getResource(icon);
			if (url == null) {
				System.out.println("Error is icon: " + icon);
				throw new IllegalArgumentException("no such icon: " + icon);
			}
			current = new ImageIcon(url);
			icons.put(icon, current);
		}
		return current;
	}

	public static Icon getIcon(String icon) {
		return instance.getIconImpl(icon);
	}
}

package swing.i18n;

import java.awt.Color;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.WeakHashMap;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.net.URL;

public final class ResourceManager {
	private static ResourceManager instance = new ResourceManager();
	private Map<String, Icon> icons = new WeakHashMap<String, Icon>();
	private ResourceBundle bundle;

	private ResourceManager() {
		bundle = ResourceBundle.getBundle("resources");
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
		return instance.getIconImpl(instance.bundle.getString(icon));
	}

	public static String getString(String str) {
		return instance.bundle.getString(str);
	}

	public static Color getColor(String color) {
		return Color.decode(getString(color));
	}
}

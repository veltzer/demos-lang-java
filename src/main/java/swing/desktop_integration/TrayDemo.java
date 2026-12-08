package swing.desktop_integration;

import java.awt.AWTException;
import java.awt.MenuItem;
import java.awt.PopupMenu;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;

public final class TrayDemo {
	private TrayDemo() {
		SystemTray tray = SystemTray.getSystemTray();
		PopupMenu menu = new PopupMenu("Hi Menu");
		menu.add(new MenuItem("Option"));

		MenuItem menuItem = new MenuItem("Quit");
		menuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				System.exit(0);
			}
		});
		menu.add(menuItem);

		ImageIcon i = new ImageIcon(getClass().getResource("/duke.gif"));
		TrayIcon ti = new TrayIcon(i.getImage(), "Tray Icon Demo", menu);
		ti.setImageAutoSize(true);
		try {
			tray.add(ti);
		} catch (AWTException e) {
			throw new IllegalStateException("no system tray here", e);
		}
	}

	public static void main(String[] argv) {
		new TrayDemo();
	}
}

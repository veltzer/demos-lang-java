package swing.layout_managers.htmllayout;

import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;

/**
 * Reads the table-html at the URL given on the command line and, when the
 * "Test" button is pressed, opens a window laid out by that table-html, just
 * as with HtmlLayoutTest. (This was an applet that took the URL from its
 * "htmlURL" parameter; browsers no longer run applets.)
 * @see HtmlLayout
 * @see HtmlLayoutTest
 */
@SuppressWarnings("serial")
public final class HtmlLayoutTestPanel extends Panel {
	private String html;
	private final String htmlURL;

	public HtmlLayoutTestPanel(String ihtmlURL) {
		htmlURL = ihtmlURL;
		try (InputStream is = URI.create(htmlURL).toURL().openStream()) {
			html = new String(is.readAllBytes(), StandardCharsets.UTF_8);
		} catch (IOException e) {
			System.err.println("HtmlLayoutTestPanel: " + e);
		}

		if (html != null) {
			setLayout(new FlowLayout());
			Button test = new Button("Test " + htmlURL);
			test.addActionListener(ev -> {
				Frame f = new HtmlLayoutTest(htmlURL, html);
				f.pack();
				f.setVisible(true);
			});
			add(test);
		}
	}

	@Override
	public void paint(Graphics g) {
		if (html == null) {
			g.setColor(Color.red);
			g.drawString("Error", 10, 40);
		}
	}

	public static void main(String[] args) {
		if (args.length != 1) {
			System.err.println("usage: HtmlLayoutTestPanel <html url>");
			return;
		}
		Frame frame = new Frame("HtmlLayoutTestPanel");
		frame.add(new HtmlLayoutTestPanel(args[0]));
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				frame.dispose();
			}
		});
		frame.pack();
		frame.setVisible(true);
	}
}

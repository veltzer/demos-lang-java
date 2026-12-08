package swing.desktop_integration;

import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.swing.AbstractAction;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public final class DesktopDemo extends JPanel {
	private static final Desktop DESKTOP = Desktop.getDesktop();
	private JFileChooser chooser = new JFileChooser();

	abstract class DesktopAction extends AbstractAction
			implements PropertyChangeListener {
		public DesktopAction() {
			setEnabled(false);
			chooser.addPropertyChangeListener(
					JFileChooser.SELECTED_FILE_CHANGED_PROPERTY, this);
		}

		public final void propertyChange(PropertyChangeEvent evt) {
			setEnabled(
					(chooser.getSelectedFile() != null) && secondCondition());
		}

		protected boolean secondCondition() {
			return true;
		}

		protected abstract void perform();

		public void actionPerformed(ActionEvent ev) {
			perform();
		}
	}

	class EditAction extends DesktopAction {
		public EditAction() {
			putValue(NAME, "Edit");
		}

		protected boolean secondCondition() {
			return DESKTOP.isSupported(Desktop.Action.EDIT);
		}

		protected void perform() {
			try {
				DESKTOP.edit(chooser.getSelectedFile());
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	class PrintAction extends DesktopAction {
		public PrintAction() {
			putValue(NAME, "Print");
		}

		protected boolean secondCondition() {
			return DESKTOP.isSupported(Desktop.Action.PRINT);
		}

		protected void perform() {
			try {
				DESKTOP.print(chooser.getSelectedFile());
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	class BrowseAction extends DesktopAction {
		public BrowseAction() {
			putValue(NAME, "Browse");
		}

		protected void perform() {
			try {
				DESKTOP.browse(chooser.getSelectedFile().toURI());
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	class OpenAction extends DesktopAction {
		public OpenAction() {
			putValue(NAME, "Open");
		}

		protected void perform() {
			try {
				DESKTOP.open(chooser.getSelectedFile());
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	class MailAction extends DesktopAction {
		public MailAction() {
			putValue(NAME, "Mail");
		}

		protected void perform() {
			// java.awt.Desktop mails through a mailto: URI, which carries no
			// attachments: the message names the chosen file instead
			String subject = URLEncoder.encode("Swing says hello",
					StandardCharsets.UTF_8).replace("+", "%20");
			String body = URLEncoder.encode(
					chooser.getSelectedFile().getAbsolutePath(),
					StandardCharsets.UTF_8).replace("+", "%20");
			try {
				DESKTOP.mail(
						new URI("mailto:?subject=" + subject + "&body=" + body));
			} catch (IOException | URISyntaxException e) {
				throw new RuntimeException(e);
			}
		}
	}

	public DesktopDemo() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		JPanel buttons = new JPanel();
		buttons.add(new JButton(new EditAction()));
		buttons.add(new JButton(new PrintAction()));
		buttons.add(new JButton(new BrowseAction()));
		buttons.add(new JButton(new OpenAction()));
		buttons.add(new JButton(new MailAction()));
		chooser.setMultiSelectionEnabled(false);
		chooser.setControlButtonsAreShown(false);
		add(buttons);
		add(chooser);
	}

	public static void main(String[] args) {
		DesktopDemo demo = new DesktopDemo();
		JFrame frm = new JFrame();
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.getContentPane().add("Center", demo);
		frm.pack();
		frm.setVisible(true);
	}
}

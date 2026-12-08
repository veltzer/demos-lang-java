package swing.desktop_integration;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Bind a file type to a program for the current user, the way the desktop
 * does it on Linux: a freedesktop .desktop entry that runs the program, made
 * the default handler of the mime type with xdg-mime. Typing an extension
 * shows the mime type the platform knows for it.
 */
@SuppressWarnings("serial")
public final class AssociationDemo extends JPanel {
	private JFileChooser chooser = new JFileChooser();
	private JTextField associationName = new JTextField(15);
	private JTextField parameters = new JTextField(15);
	private JTextField fileExtension = new JTextField(15);
	private JTextField mimeType = new JTextField(15);

	abstract class DocumentProxy implements DocumentListener {
		public void changedUpdate(DocumentEvent e) {
			update();
		}

		public void insertUpdate(DocumentEvent e) {
			update();
		}

		public void removeUpdate(DocumentEvent e) {
			update();
		}

		protected abstract void update();
	}

	public AssociationDemo() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		chooser.setMultiSelectionEnabled(false);
		chooser.setControlButtonsAreShown(false);
		add(createPair("Name", associationName));
		add(createPair("Parameters", parameters));
		add(createPair("File Extension", fileExtension));
		add(createPair("Mime Type", mimeType));
		add(chooser);
		JButton bind = new JButton("Bind");
		bind.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				try {
					bind(associationName.getText(),
							chooser.getSelectedFile().getAbsolutePath() + " "
									+ parameters.getText(),
							mimeType.getText());
				} catch (IOException e) {
					throw new RuntimeException(e);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});
		add(bind);
		fileExtension.getDocument().addDocumentListener(new DocumentProxy() {
			protected void update() {
				if (fileExtension.getText().length() > 0) {
					try {
						String type = Files.probeContentType(
								Path.of("file." + fileExtension.getText()));
						if (type != null) {
							mimeType.setText(type);
						}
					} catch (IOException e) {
						throw new RuntimeException(e);
					}
				}
			}
		});
	}

	private static void bind(String name, String command, String mime)
			throws IOException, InterruptedException {
		Path dir = Path.of(System.getProperty("user.home"), ".local", "share",
				"applications");
		Files.createDirectories(dir);
		String entry = name + ".desktop";
		Files.writeString(dir.resolve(entry),
				"[Desktop Entry]\nType=Application\nName=" + name + "\nExec="
						+ command + " %f\nMimeType=" + mime + ";\n",
				StandardCharsets.UTF_8);
		new ProcessBuilder("xdg-mime", "default", entry, mime).inheritIO()
				.start().waitFor();
	}

	private Box createPair(String label, JComponent cmp) {
		Box pair = new Box(BoxLayout.X_AXIS);
		pair.add(new JLabel(label));
		pair.add(Box.createHorizontalStrut(4));
		pair.add(cmp);
		return pair;
	}

	public static void main(String[] args) {
		AssociationDemo demo = new AssociationDemo();
		JFrame frm = new JFrame();
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.getContentPane().add("Center", demo);
		frm.pack();
		frm.setVisible(true);
	}
}

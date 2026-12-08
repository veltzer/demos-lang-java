package programming.labs.lab1501networking_sol;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.io.IOException;

public class TestClient implements ActionListener {
	private Socket socket;
	private DataInputStream in;
	private DataOutputStream out;
	private ChatClientFrame frame;

	@SuppressWarnings("this-escape")
	public TestClient() {
		try {
			socket = new Socket("localhost", 2525);
			in = new DataInputStream(socket.getInputStream());
			out = new DataOutputStream(socket.getOutputStream());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		frame = new ChatClientFrame();
		frame.init(this);
	}

	public void read() {
		try {
			while (true) {
				frame.addMessage(in.readUTF());
			}
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public void actionPerformed(ActionEvent ae) {
		try {
			out.writeUTF(frame.getMessage());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public void finalize_it() {
		try {
			socket.close();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public static void main(String[] args) {
		TestClient test = new TestClient();
		test.read();
	}
}

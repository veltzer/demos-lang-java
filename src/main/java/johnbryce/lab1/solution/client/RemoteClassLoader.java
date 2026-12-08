package johnbryce.lab1.solution.client;

import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.net.Socket;
import java.io.IOException;

public class RemoteClassLoader extends ClassLoader {

	private String host;
	private int port;
	private ObjectInputStream in;
	private DataOutputStream out;

	public RemoteClassLoader(String ihost, int iport) {
		host = ihost;
		port = iport;
	}

	public Class<?> findClass(String className) {
		try {
			Socket s = new Socket(host, port);
			out = new DataOutputStream(s.getOutputStream());
			out.writeUTF(className);
			in = new ObjectInputStream(s.getInputStream());
			byte[] classData = (byte[]) in.readObject();
			s.close();
			if (classData == null) {
				throw new NoClassDefFoundError();
			}
			return defineClass(className, classData, 0, classData.length);
		} catch (IOException | ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
	}
}

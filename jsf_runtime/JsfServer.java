import java.io.File;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

/**
 * Serves every webapp directory under a folder, each at its own name, from
 * an embedded Tomcat on a free port, and prints that port. Used by
 * scripts/jsf_runtime_test.py to run the JSF demos.
 */
public final class JsfServer {
	private JsfServer() {
	}

	/**
	 * Start the server.
	 *
	 * @param args the folder of webapps and Tomcat's work folder
	 * @throws LifecycleException when Tomcat cannot start
	 */
	public static void main(final String[] args) throws LifecycleException {
		Tomcat tomcat = new Tomcat();
		tomcat.setBaseDir(new File(args[1]).getAbsolutePath());
		tomcat.setPort(0);
		File[] apps = new File(args[0]).listFiles();
		if (apps == null) {
			throw new IllegalArgumentException("not a folder: " + args[0]);
		}
		for (File app : apps) {
			tomcat.addWebapp("/" + app.getName(), app.getAbsolutePath());
		}
		tomcat.getConnector();
		tomcat.start();
		System.out.println("port " + tomcat.getConnector().getLocalPort());
		System.out.flush();
		tomcat.getServer().await();
	}
}

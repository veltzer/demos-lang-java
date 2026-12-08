package rcp.server;

import java.util.Iterator;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.debug.core.DebugException;
import org.eclipse.debug.core.model.IProcess;
import org.eclipse.wst.server.core.IModule;
import org.eclipse.wst.server.core.IServer;
import org.eclipse.wst.server.core.model.IModuleResourceDelta;
import org.eclipse.wst.server.core.model.ServerBehaviourDelegate;

public class ServerBehaviour extends ServerBehaviourDelegate {

	private static final String ERR_STRING1 = "cannot stop stopped";
	private static final String ERR_STRING2 = "cannot stop process";

	private IProcess process;

	/**
	 * This is probably a hook to handle changes to server configuration. Set
	 * the server to restart here...
	 */
	@Override
	public void handleResourceChange() {
		super.handleResourceChange();
		trace("resource has changed");

		Iterator<?> iterator = getAllModules().iterator();
		while (iterator.hasNext()) {
			IModule[] module = (IModule[]) iterator.next();
			IModuleResourceDelta[] delta = getPublishedResourceDelta(module);
			if (delta == null || delta.length == 0) {
				continue;
			}
			trace("in here");
		}
	}

	@Override
	public void stop(boolean force) {
		trace("stop");
		if (getServer().getServerState() == IServer.STATE_STOPPED) {
			throw new RuntimeException(ERR_STRING1);
		}
		setServerState(IServer.STATE_STOPPING);
		try {
			process.terminate();
		} catch (DebugException e) {
			throw new RuntimeException(ERR_STRING2);
		}
		setServerState(IServer.STATE_STOPPED);
	}

	@Override
	public IStatus publish(int kind, IProgressMonitor monitor) {
		trace("publish");
		return super.publish(kind, monitor);
	}

	/**
	 * The framework publishes module by module; this traces what changed in
	 * each one since the last publish.
	 */
	@Override
	protected void publishModule(int kind, int deltaKind, IModule[] module,
			IProgressMonitor monitor) throws CoreException {
		super.publishModule(kind, deltaKind, module, monitor);
		trace("publishModule(int, int, IModule[])");
		IModuleResourceDelta[] delta = getPublishedResourceDelta(module);
		for (IModuleResourceDelta del : delta) {
			trace(del.getModuleRelativePath().toFile().getName());
		}
	}

	private void trace(String string) {
		System.out.println(string);
	}

	public void setServerStatePub(int stateStarted) {
		setServerState(stateStarted);
	}

	public void setProcess(IProcess iProcess) {
		process = iProcess;
	}
}

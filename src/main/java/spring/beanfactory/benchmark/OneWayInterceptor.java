package spring.beanfactory.benchmark;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class OneWayInterceptor implements MethodInterceptor {
	@Override
	public Object invoke(final MethodInvocation inv) throws Throwable {

		Thread oneWay = new Thread(new Runnable() {
			// proceed() declares Throwable: whatever the advised method throws
			// ends this thread, wrapped.
			@SuppressWarnings("checkstyle:IllegalCatch")
			public void run() {
				try {
					inv.proceed();
				} catch (Throwable e) {
					throw new RuntimeException(e);
				}
			}
		});
		oneWay.start();
		return null;
	}
}

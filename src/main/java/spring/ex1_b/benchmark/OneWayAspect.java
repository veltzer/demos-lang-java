package spring.ex1_b.benchmark;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class OneWayAspect {
	@Around("execution(* spring.ex1_b.sorter.Sorter.sort(..))")
	public Object invoke(final ProceedingJoinPoint pjp) {

		Thread oneWay = new Thread(new Runnable() {
			// proceed() declares Throwable: whatever the advised method throws
			// ends this thread, wrapped.
			@SuppressWarnings("checkstyle:IllegalCatch")
			public void run() {
				try {
					pjp.proceed();
				} catch (Throwable e) {
					throw new RuntimeException(e);
				}
			}
		});
		oneWay.start();
		return null;
	}
}

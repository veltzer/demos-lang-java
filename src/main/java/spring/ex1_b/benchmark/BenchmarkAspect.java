package spring.ex1_b.benchmark;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class BenchmarkAspect {
	// Around advice passes on whatever the advised method throws, and
	// ProceedingJoinPoint.proceed() declares Throwable.
	@SuppressWarnings("checkstyle:IllegalThrows")
	@Around("execution(* spring.ex1_b.sorter.Sorter.*(..))")
	public Object invoke(ProceedingJoinPoint pjp) throws Throwable {
		long startTime = System.currentTimeMillis();
		Object result = pjp.proceed();
		long endTime = System.currentTimeMillis();
		System.out.println("Time took for: " + pjp.getSignature().toLongString()
				+ " was: " + (endTime - startTime) + " Milliseconds.");
		return result;
	}
}

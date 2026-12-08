package spring.tests.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect("perthis(within(spring.tests.MyBean))")
public class AspectInstansiationTest {
	// Around advice passes on whatever the advised method throws, and
	// ProceedingJoinPoint.proceed() declares Throwable.
	@SuppressWarnings("checkstyle:IllegalThrows")
	@Around("within(spring.tests.MyBean)")
	public Object log(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("instance " + hashCode());
		Object r = pjp.proceed();
		return r;
	}
}

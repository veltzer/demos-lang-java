package spring.tests.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.DeclareParents;
import org.springframework.core.annotation.Order;

@Aspect
@Order(1)
public class UsageTrackingAspect {
	@DeclareParents(value = "spring.tests.MyBean", defaultImpl = DefaultUsageTracked.class)
	private static UsageTracked mixin;

	// -------------------------

	@Before("within(spring.tests.MyBean) && this(usageTracked)")
	public void recordUsage(UsageTracked usageTracked) {
		usageTracked.inc();
	}
}

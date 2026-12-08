package spring.ex1.benchmark;

import spring.ex1.sorter.Sorted;
import spring.ex1.sorter.SortedImpl;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.DeclareParents;

@Aspect
public class SortableAspect {
	@DeclareParents(value = "spring.ex1.sorter.impl.SorterImpl+", defaultImpl = SortedImpl.class)
	private static Sorted mixin;

	@Before("execution(* spring.ex1.*.*.sort(..)) &&" + "this(sorted)")
	public void setSorted(Sorted sorted) {
		sorted.setSorted();
	}

}

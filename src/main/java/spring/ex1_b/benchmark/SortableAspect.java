package spring.ex1_b.benchmark;

import spring.ex1_b.sorter.Sorted;
import spring.ex1_b.sorter.SortedImpl;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclareParents;

@Aspect
public class SortableAspect {
	@DeclareParents(value = "spring.ex1_b.sorter.impl.SorterImpl+", defaultImpl = SortedImpl.class)
	private static Sorted mixin;

	@AfterReturning("execution(* spring.ex1_b.*.*.sort(..)) &&" + "this(sorted)")
	public void setSorted(Sorted sorted) {
		sorted.setSorted();
	}

}

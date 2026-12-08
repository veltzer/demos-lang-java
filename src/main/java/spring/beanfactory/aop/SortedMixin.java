package spring.beanfactory.aop;

import org.springframework.aop.support.DefaultIntroductionAdvisor;

import spring.beanfactory.sorter.Sorted;

@SuppressWarnings("serial")
public class SortedMixin extends DefaultIntroductionAdvisor {

	public SortedMixin() {
		super(new SortedIntroducer(), Sorted.class);
	}
}

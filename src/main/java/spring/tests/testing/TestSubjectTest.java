package spring.tests.testing;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig
public class TestSubjectTest {
	private TestSubject testSubject;

	@Autowired
	public void setTestSubject(TestSubject itestSubject) {
		testSubject = itestSubject;
	}

	// ----------------- TESTS -------------------

	@Test
	public void checkNumberWithPositiveNumber() {
		assertTrue(testSubject.checkNumber(12) == 1,
				"Positive values should return 1");
	}

	@Test
	public void checkNumberWithNegativeNumber() {
		assertTrue(testSubject.checkNumber(-2) == -1,
				"Negative values should return -1");
	}

	@Test
	public void checkNumberWithZero() {
		assertThrows(IllegalArgumentException.class,
				() -> testSubject.checkNumber(0));
	}

	// ---------

	@Test
	public void getAndCheckNumber() {
		int a = testSubject.getAndCheckNumber();

		System.out.println(a);
		// ?!??!?!?!
	}

}

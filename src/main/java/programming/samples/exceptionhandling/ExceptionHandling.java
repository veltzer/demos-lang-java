package programming.samples.exceptionhandling;

public abstract class ExceptionHandling {

	/**
	 * @param args
	 * @throws NegativeNumberException
	 */
	public static void main(String[] args) throws NegativeNumberException {
		double r1 = 0;
		try {
			r1 = sqrt(9);
		} catch (NegativeNumberException e) {
			throw new RuntimeException(e);
		}
		System.out.println(r1);
		double r2 = sqrt(-9);
		System.out.println(r2);
	}

	public static double sqrt(double number) throws NegativeNumberException {
		if (number < 0) {
			throw new NegativeNumberException(number);
		}
		return Math.sqrt(number);
	}

	/** A checked exception: whoever calls sqrt must catch it or declare it. */
	public static final class NegativeNumberException extends Exception {
		private static final long serialVersionUID = 1L;

		public NegativeNumberException(double number) {
			super("no real square root of " + number);
		}
	}

}

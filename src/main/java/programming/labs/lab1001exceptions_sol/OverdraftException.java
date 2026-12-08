package programming.labs.lab1001exceptions_sol;

@SuppressWarnings("serial")
public class OverdraftException extends RuntimeException {
	private final double amount;
	private final double limit;
	private final double balance;
	private final String accountId;

	/**
	 * @param amount
	 * @param limit
	 * @param balance
	 * @param accountId
	 */
	public OverdraftException(double iamount, double ilimit, double ibalance,
			String iaccountId) {
		super();
		amount = iamount;
		limit = ilimit;
		balance = ibalance;
		accountId = iaccountId;
	}

	public double getAmount() {
		return amount;
	}

	public double getLimit() {
		return limit;
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountId() {
		return accountId;
	}
}

package spring.tests;

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

public class Tx {
	private PlatformTransactionManager txManager;

	// The transaction template: whatever the work throws, the transaction is
	// rolled back.
	@SuppressWarnings("checkstyle:IllegalCatch")
	public void doIt() {
		TransactionDefinition def = new DefaultTransactionDefinition(
				TransactionDefinition.PROPAGATION_NESTED);

		TransactionStatus tx = txManager.getTransaction(def);

		try {
			// do something
			txManager.commit(tx);
		} catch (Exception e) {
			txManager.rollback(tx);
		}

	}
}

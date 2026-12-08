package programming.samples.rmi;

import java.rmi.Naming;
import java.net.MalformedURLException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public abstract class BankClient {
	public static void main(String[] args) {
		try {
			Bank bank = (Bank) Naming.lookup("rmi://localhost/myBank");
			String accId = bank.open("john", 0);
			bank.deposit(accId, 900);
			Account acc = bank.find(accId);
			System.out.println(acc);
			acc.deposit(800);
		} catch (RemoteException | NotBoundException | MalformedURLException e) {
			throw new RuntimeException(e);
		}
	}
}

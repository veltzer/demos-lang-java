package webservices.addressbook.service;

import jakarta.jws.HandlerChain;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import java.util.HashMap;
import java.util.Map;

@WebService
@HandlerChain(file = "webservices/addressbook/service/handler-chains.xml")
public class AddressBook {
	private Map<String, Address> addresses = new HashMap<String, Address>();

	@WebMethod
	public void addAddress(String name, Address address) {
		addresses.put(name, address);
	}

	@WebMethod
	public Address getAddress(String name) {
		return addresses.get(name);
	}
}

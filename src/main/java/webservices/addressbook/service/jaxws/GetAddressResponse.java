package webservices.addressbook.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "getAddressResponse", namespace = "http://service.addressbook/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAddressResponse", namespace = "http://service.addressbook/")
public class GetAddressResponse {

	@XmlElement(name = "return", namespace = "")
	private webservices.addressbook.service.Address vreturn;

	public webservices.addressbook.service.Address getReturn() {
		return vreturn;
	}

	public void setReturn(webservices.addressbook.service.Address ivreturn) {
		vreturn = ivreturn;
	}
}

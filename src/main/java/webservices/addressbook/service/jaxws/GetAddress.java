
package webservices.addressbook.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "getAddress", namespace = "http://service.addressbook/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAddress", namespace = "http://service.addressbook/")
public class GetAddress {

	@XmlElement(name = "arg0", namespace = "")
	private String arg0;

	public String getArg0() {
		return arg0;
	}

	public void setArg0(String iarg0) {
		arg0 = iarg0;
	}

}

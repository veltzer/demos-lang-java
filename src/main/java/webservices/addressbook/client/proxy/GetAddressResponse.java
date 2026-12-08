
package webservices.addressbook.client.proxy;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 * <p>Java class for getAddressResponse complex type. <p>The following schema
 * fragment specifies the expected content contained within this class. <pre>
 * &lt;complexType name="getAddressResponse"> &lt;complexContent>
 * &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 * &lt;sequence> &lt;element name="return"
 * type="{http://service.addressbook/}address" minOccurs="0"/> &lt;/sequence>
 * &lt;/restriction> &lt;/complexContent> &lt;/complexType> </pre>
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAddressResponse", propOrder = {
		"vreturn"
})
public class GetAddressResponse {

	@XmlElement(name = "return")
	private Address vreturn;

	/**
	 * Gets the value of the return property.
	 * @return possible object is {@link Address }
	 */
	public Address getReturn() {
		return vreturn;
	}

	/**
	 * Sets the value of the return property.
	 * @param value allowed object is {@link Address }
	 */
	public void setReturn(Address value) {
		vreturn = value;
	}

}

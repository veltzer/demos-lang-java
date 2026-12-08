
package webservices.helloworld.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "sayHello", namespace = "http://service.helloworld/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sayHello", namespace = "http://service.helloworld/")
public class SayHello {
	@XmlElement(name = "arg0", namespace = "")
	private String arg0;

	/**
	 * @return returns String
	 */
	public String getArg0() {
		return this.arg0;
	}

	/**
	 * @param arg0 the value for the arg0 property
	 */
	public void setArg0(String iarg0) {
		arg0 = iarg0;
	}
}

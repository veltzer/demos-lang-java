
package webservices.calendar.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "hebDayNameResponse", namespace = "http://service.calendar/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hebDayNameResponse", namespace = "http://service.calendar/")
public class HebDayNameResponse {

	@XmlElement(name = "return", namespace = "")
	private String vreturn;

	/**
	 * @return returns String
	 */
	public String getReturn() {
		return vreturn;
	}

	/**
	 * @param _return the value for the _return property
	 */
	public void setReturn(String ireturn) {
		vreturn = ireturn;
	}

}

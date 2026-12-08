package webservices.calendar.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "hebDayOfWeekResponse", namespace = "http://service.calendar/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hebDayOfWeekResponse", namespace = "http://service.calendar/")
public class HebDayOfWeekResponse {

	@XmlElement(name = "return", namespace = "")
	private String vreturn;

	public String getReturn() {
		return vreturn;
	}

	public void setReturn(String ireturn) {
		vreturn = ireturn;
	}

}

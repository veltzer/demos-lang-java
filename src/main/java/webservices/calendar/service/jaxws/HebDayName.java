
package webservices.calendar.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "hebDayName", namespace = "http://service.calendar/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hebDayName", namespace = "http://service.calendar/")
public class HebDayName {

	@XmlElement(name = "arg0", namespace = "")
	private int arg0;

	public int getArg0() {
		return arg0;
	}

	public void setArg0(int iarg0) {
		arg0 = iarg0;
	}

}

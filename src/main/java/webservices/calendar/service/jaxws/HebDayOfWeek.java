
package webservices.calendar.service.jaxws;

import java.util.Date;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "hebDayOfWeek", namespace = "http://service.calendar/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hebDayOfWeek", namespace = "http://service.calendar/")
public class HebDayOfWeek {

	@XmlElement(name = "arg0", namespace = "")
	private Date arg0;

	public Date getArg0() {
		return arg0;
	}

	public void setArg0(Date iarg0) {
		arg0 = iarg0;
	}

}

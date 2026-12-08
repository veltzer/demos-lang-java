
package webservices.calendar.client.proxy;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

/**
 * This object contains factory methods for each Java content interface and Java
 * element interface generated in the calendar.client.proxy package. <p>An
 * ObjectFactory allows you to programatically construct new instances of the
 * Java representation for XML content. The Java representation of XML content
 * can consist of schema derived interfaces and classes representing the binding
 * of schema type definitions, element declarations and model groups. Factory
 * methods for each of these are provided in this class.
 */
@XmlRegistry
public class ObjectFactory {

	private static final QName HEBDAYNAMERESPONSE_QNAME = new QName(
			"http://service.calendar/", "hebDayNameResponse");
	private static final QName HEBDAYNAME_QNAME = new QName(
			"http://service.calendar/", "hebDayName");
	private static final QName HEBDAYOFWEEKRESPONSE_QNAME = new QName(
			"http://service.calendar/", "hebDayOfWeekResponse");
	private static final QName HEBDAYOFWEEK_QNAME = new QName(
			"http://service.calendar/", "hebDayOfWeek");

	/**
	 * Create a new ObjectFactory that can be used to create new instances of
	 * schema derived classes for package: calendar.client.proxy
	 */
	public ObjectFactory() {
	}

	/**
	 * Create an instance of {@link HebDayOfWeekResponse }
	 */
	public HebDayOfWeekResponse createHebDayOfWeekResponse() {
		return new HebDayOfWeekResponse();
	}

	/**
	 * Create an instance of {@link HebDayName }
	 */
	public HebDayName createHebDayName() {
		return new HebDayName();
	}

	/**
	 * Create an instance of {@link HebDayNameResponse }
	 */
	public HebDayNameResponse createHebDayNameResponse() {
		return new HebDayNameResponse();
	}

	/**
	 * Create an instance of {@link HebDayOfWeek }
	 */
	public HebDayOfWeek createHebDayOfWeek() {
		return new HebDayOfWeek();
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link HebDayNameResponse }{@code >}}
	 */
	@XmlElementDecl(namespace = "http://service.calendar/", name = "hebDayNameResponse")
	public JAXBElement<HebDayNameResponse> createHebDayNameResponse(
			HebDayNameResponse value) {
		return new JAXBElement<HebDayNameResponse>(HEBDAYNAMERESPONSE_QNAME,
				HebDayNameResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link HebDayName }
	 * {@code >}}
	 */
	@XmlElementDecl(namespace = "http://service.calendar/", name = "hebDayName")
	public JAXBElement<HebDayName> createHebDayName(HebDayName value) {
		return new JAXBElement<HebDayName>(HEBDAYNAME_QNAME, HebDayName.class,
				null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link HebDayOfWeekResponse }{@code >}}
	 */
	@XmlElementDecl(namespace = "http://service.calendar/", name = "hebDayOfWeekResponse")
	public JAXBElement<HebDayOfWeekResponse> createHebDayOfWeekResponse(
			HebDayOfWeekResponse value) {
		return new JAXBElement<HebDayOfWeekResponse>(HEBDAYOFWEEKRESPONSE_QNAME,
				HebDayOfWeekResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link HebDayOfWeek }
	 * {@code >}}
	 */
	@XmlElementDecl(namespace = "http://service.calendar/", name = "hebDayOfWeek")
	public JAXBElement<HebDayOfWeek> createHebDayOfWeek(HebDayOfWeek value) {
		return new JAXBElement<HebDayOfWeek>(HEBDAYOFWEEK_QNAME,
				HebDayOfWeek.class, null, value);
	}

}

package webservices.calendar.client;

import jakarta.xml.soap.MessageFactory;
import javax.xml.namespace.QName;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPBodyElement;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;

public abstract class CalendarSAAJClient {
	public static void main(String[] args) {
		try {
			String result = hebDayNum(7);
			System.out.println("Result: " + result);
		} catch (SOAPException e) {
			throw new RuntimeException(e);
		}
	}

	private static String hebDayNum(int dayNum) throws SOAPException {
		MessageFactory messageFactory = MessageFactory.newInstance();
		SOAPMessage message = messageFactory.createMessage();

		// Create objects for the message parts
		SOAPPart soapPart = message.getSOAPPart();
		SOAPEnvelope envelope = soapPart.getEnvelope();
		SOAPBody body = envelope.getBody();

		QName bodyName = new QName("http://service.calendar/", "hebDayName");

		SOAPBodyElement bodyElement = body.addBodyElement(bodyName);

		// Add content
		bodyElement.addChildElement("dayNum").addTextNode(dayNum + "");

		String destination = "http://localhost:8080/services/hebcalendar";

		SOAPConnectionFactory soapConnFactory = SOAPConnectionFactory
				.newInstance();
		SOAPConnection connection = soapConnFactory.createConnection();

		SOAPMessage response = connection.call(message, destination);

		body = response.getSOAPBody();
		SOAPElement resElement = (SOAPElement) body.getChildElements(
				new QName("http://service.calendar/", "hebDayNameResponse"))
				.next();

		return resElement.getTextContent();
	}
}

package webservices.calendar.client;

import webservices.calendar.client.proxy.HebCalendar;
import webservices.calendar.client.proxy.HebDayOfWeekResponse;
import jakarta.xml.ws.AsyncHandler;
import jakarta.xml.ws.Response;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import webservices.calendar.client.proxy.HebCalendarService;
import java.util.concurrent.ExecutionException;

public abstract class CalendarAsyncClient {

	/**
	 * @param args
	 * @throws DatatypeConfigurationException
	 */
	public static void main(String[] args)
			throws DatatypeConfigurationException {
		HebCalendarService service = new HebCalendarService();
		HebCalendar port = service.getHebCalendarPort();
		AsyncHandler<HebDayOfWeekResponse> handler = new AsyncHandler<HebDayOfWeekResponse>() {
			public void handleResponse(Response<HebDayOfWeekResponse> res) {
				try {
					System.out.println(
							"Response arrived: " + res.get().getReturn());
				} catch (InterruptedException | ExecutionException e) {
					throw new RuntimeException(e);
				}
			}
		};
		DatatypeFactory factory = DatatypeFactory.newInstance();
		XMLGregorianCalendar date = factory.newXMLGregorianCalendar(
				(GregorianCalendar) GregorianCalendar.getInstance());
		port.hebDayOfWeekAsync(date, handler);
		System.out.println("Waiting for the response...");
	}
}

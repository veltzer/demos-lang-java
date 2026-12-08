package ejbwl.exercises.solutions.client_source.clients;

import jakarta.jms.Queue;
import jakarta.jms.QueueConnection;
import jakarta.jms.QueueConnectionFactory;
import jakarta.jms.QueueSender;
import jakarta.jms.QueueSession;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;

import javax.naming.InitialContext;

/**
 * A simple JMS client that places a cancellation requests into a dedicated
 * queue.
 */
public abstract class CancellationClient {

	public static void main(String[] args) throws Exception {
		InitialContext ctx = new InitialContext();

		// Prepare:
		// connection factory, connection, queue, session, sender
		QueueConnectionFactory qConFact = (QueueConnectionFactory) ctx
				.lookup("jms/qCon1");
		QueueConnection qCon = qConFact.createQueueConnection();
		Queue queue = (Queue) ctx.lookup("jms/q1");
		QueueSession qSession = qCon.createQueueSession(false,
				Session.AUTO_ACKNOWLEDGE);
		QueueSender sender = qSession.createSender(queue);

		// Send message:
		TextMessage msg = qSession.createTextMessage();
		String cancellationText = "cancel 0.07706566154030858";
		msg.setText(cancellationText);
		sender.send(msg);
		System.out.println("Message has been sent");

		// Release resources:
		sender.close();
		qSession.close();
		qCon.close();
	}
}

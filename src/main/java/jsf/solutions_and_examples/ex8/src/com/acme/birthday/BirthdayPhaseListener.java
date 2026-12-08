package jsf.solutions_and_examples.ex8.src.com.acme.birthday;

import jakarta.el.ValueExpression;
import jakarta.faces.application.Application;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseEvent;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.PhaseListener;

public class BirthdayPhaseListener implements PhaseListener {
	private static final long serialVersionUID = 1L;

	public void afterPhase(PhaseEvent event) {
	}

	public void beforePhase(PhaseEvent event) {
		FacesContext ctx = event.getFacesContext();
		Application app = ctx.getApplication();

		if (ctx.getViewRoot().getViewId().contains("index")) {
			ValueExpression vb = app.getExpressionFactory().createValueExpression(
					ctx.getELContext(), "#{login.loggedIn}", Boolean.class);
			boolean loggedIn = (Boolean) vb.getValue(ctx.getELContext());

			if (!loggedIn) {
				System.out.println("Not logged in, transferred to login");
				app.getNavigationHandler().handleNavigation(ctx, null, "login");
			}

		}
	}

	public PhaseId getPhaseId() {
		return PhaseId.RENDER_RESPONSE;
	}

}

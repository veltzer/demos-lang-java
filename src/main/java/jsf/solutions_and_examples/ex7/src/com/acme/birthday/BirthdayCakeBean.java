package jsf.solutions_and_examples.ex7.src.com.acme.birthday;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import jakarta.faces.component.UICommand;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIPanel;
import java.util.List;
import java.util.Locale;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.html.HtmlGraphicImage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.validator.ValidatorException;

@Named("cake")
@SessionScoped
public class BirthdayCakeBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private static final int MIN_AGE = 1;
	private static final int MAX_AGE = 120;
	private int userAge;

	public int getUserAge() {
		return userAge;
	}

	public void setUserAge(int iuserAge) {
		userAge = iuserAge;
	}

	public void showCake(ActionEvent event) {
		UIComponent root = FacesContext.getCurrentInstance().getViewRoot();
		UIPanel cake = (UIPanel) root.findComponent("cake");
		cake.setRendered(true);
		List<UIComponent> cakeParts = cake.getChildren();
		cakeParts.clear();

		HtmlGraphicImage cakeLeftSide = new HtmlGraphicImage();
		cakeLeftSide.setUrl("images/cake_left.gif");
		cakeParts.add(cakeLeftSide);

		for (int i = 0; i < userAge; i++) {
			HtmlGraphicImage candle = new HtmlGraphicImage();
			candle.setUrl("images/candle_on.gif");
			cakeParts.add(candle);
		}

		HtmlGraphicImage cakeRightSide = new HtmlGraphicImage();
		cakeRightSide.setUrl("images/cake_right.gif");
		cakeParts.add(cakeRightSide);
	}

	public void clearCake() {
		UIComponent root = FacesContext.getCurrentInstance().getViewRoot();
		UIPanel cake = (UIPanel) root.findComponent("cake");
		cake.setRendered(false);
		cake.getChildren().clear();
	}

	public void validateAge(FacesContext context, UIComponent component,
			Object newValue) {
		int newVal = ((Integer) newValue).intValue();
		if (newVal < MIN_AGE) {
			clearCake();
			throw new ValidatorException(new FacesMessage("Too young."));
		}
		if (newVal > MAX_AGE) {
			clearCake();
			throw new ValidatorException(new FacesMessage("Too old."));
		}
	}

	public void setCurLocale(ActionEvent event) {
		UICommand curCommand = (UICommand) event.getComponent();
		String lang = (String) curCommand.getValue();

		Locale locale = Locale.of(lang);
		System.out.println("Current locale: " + locale);
		FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);
	}

}

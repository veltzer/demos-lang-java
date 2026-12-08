package jsf.solutions_and_examples.ex5.src.com.acme.birthday;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIPanel;
import java.util.List;

import jakarta.faces.component.html.HtmlGraphicImage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;

@Named("cake")
@SessionScoped
public class BirthdayCakeBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private int userAge;

	public int getUserAge() {
		return userAge;
	}

	public void setUserAge(int iuserAge) {
		userAge = iuserAge;
	}

	@SuppressWarnings("unchecked")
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
}

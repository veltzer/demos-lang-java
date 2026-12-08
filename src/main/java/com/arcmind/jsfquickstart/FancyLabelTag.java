package com.arcmind.jsfquickstart;

import jakarta.faces.component.UIComponent;
import jakarta.faces.view.facelets.ComponentConfig;
import jakarta.faces.view.facelets.ComponentHandler;
import jakarta.faces.view.facelets.FaceletContext;
import jakarta.faces.view.facelets.TagAttribute;

/**
 * The Facelets handler of the arcmind.Label component: copies the tag's
 * label, for, errorStyleClass and errorStyle attributes onto the component it
 * creates.
 */
public final class FancyLabelTag extends ComponentHandler {

	private final TagAttribute label;
	private final TagAttribute forComponent;
	private final TagAttribute errorStyleClass;
	private final TagAttribute errorStyle;

	public FancyLabelTag(ComponentConfig config) {
		super(config);
		label = getAttribute("label");
		forComponent = getAttribute("for");
		errorStyleClass = getAttribute("errorStyleClass");
		errorStyle = getAttribute("errorStyle");
	}

	private static String value(TagAttribute attribute, FaceletContext ctx,
			String otherwise) {
		return attribute == null ? otherwise : attribute.getValue(ctx);
	}

	@Override
	public void onComponentCreated(FaceletContext ctx, UIComponent component,
			UIComponent parent) {
		FancyLabelComponent fancy = (FancyLabelComponent) component;
		fancy.setLabel(value(label, ctx, null));
		fancy.setErrorStyleClass(value(errorStyleClass, ctx, ""));
		fancy.setFor(value(forComponent, ctx, null));
		fancy.setErrorStyle(value(errorStyle, ctx, ""));
	}
}

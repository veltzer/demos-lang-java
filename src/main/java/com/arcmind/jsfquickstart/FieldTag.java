package com.arcmind.jsfquickstart;

import jakarta.el.ValueExpression;
import jakarta.faces.component.UIComponent;
import jakarta.faces.view.facelets.ComponentConfig;
import jakarta.faces.view.facelets.ComponentHandler;
import jakarta.faces.view.facelets.FaceletContext;
import jakarta.faces.view.facelets.TagAttribute;

/**
 * The Facelets handler of the arcmind.Field component: copies the tag's
 * label, errorStyleClass, errorStyle and required attributes onto the
 * component it creates, and binds its value to the tag's value expression.
 */
public final class FieldTag extends ComponentHandler {

	private final TagAttribute label;
	private final TagAttribute errorStyleClass;
	private final TagAttribute errorStyle;
	private final TagAttribute required;
	private final TagAttribute value;

	public FieldTag(ComponentConfig config) {
		super(config);
		label = getAttribute("label");
		errorStyleClass = getAttribute("errorStyleClass");
		errorStyle = getAttribute("errorStyle");
		required = getAttribute("required");
		value = getAttribute("value");
	}

	private static String text(TagAttribute attribute, FaceletContext ctx,
			String otherwise) {
		return attribute == null ? otherwise : attribute.getValue(ctx);
	}

	@Override
	public void onComponentCreated(FaceletContext ctx, UIComponent component,
			UIComponent parent) {
		((FieldComponent) component).setLabel(text(label, ctx, null));
		component.getAttributes().put("errorStyleClass",
				text(errorStyleClass, ctx, ""));
		component.getAttributes().put("errorStyle", text(errorStyle, ctx, ""));
		((FieldComponent) component)
				.setRequired(required != null && required.getBoolean(ctx));
		if (value != null) {
			ValueExpression binding = value.getValueExpression(ctx,
					Object.class);
			System.out.printf("onComponentCreated class=%s expression=%s%n",
					binding.getType(ctx.getFacesContext().getELContext()),
					binding.getExpressionString());
			component.setValueExpression("value", binding);
		}
	}
}

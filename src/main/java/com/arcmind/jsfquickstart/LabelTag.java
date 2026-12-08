package com.arcmind.jsfquickstart;

import jakarta.faces.component.UIComponent;
import jakarta.faces.view.facelets.ComponentConfig;
import jakarta.faces.view.facelets.ComponentHandler;
import jakarta.faces.view.facelets.FaceletContext;
import jakarta.faces.view.facelets.TagAttribute;

/**
 * The Facelets handler of the simple.Label component: copies the tag's label
 * attribute onto the component it creates.
 */
public final class LabelTag extends ComponentHandler {

	private final TagAttribute label;

	public LabelTag(ComponentConfig config) {
		super(config);
		label = getAttribute("label");
	}

	@Override
	public void onComponentCreated(FaceletContext ctx, UIComponent component,
			UIComponent parent) {
		if (label != null) {
			((LabelComponent) component).setLabel(label.getValue(ctx));
		}
	}
}

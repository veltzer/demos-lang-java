package com.arcmind.jsfquickstart;

import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;

public final class FieldComponent extends UIInput {

	private String label;

	public FieldComponent() {
		setRendererType("arcmind.Field");
	}

	@Override
	public Object saveState(FacesContext context) {
		Object[] values = new Object[2];
		values[0] = super.saveState(context);
		values[1] = label;
		return (Object) values;
	}

	@Override
	public void restoreState(FacesContext context, Object state) {
		Object[] values = (Object[]) state;
		super.restoreState(context, values[0]);
		label = (String) values[1];
	}

	/**
	 * @return Returns the label.
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @param label The label to set.
	 */
	public void setLabel(String ilabel) {
		label = ilabel;
	}

	@Override
	public String getFamily() {
		return "arcmind.Field";
	}

	public boolean isError() {
		return !this.isValid();
	}

}

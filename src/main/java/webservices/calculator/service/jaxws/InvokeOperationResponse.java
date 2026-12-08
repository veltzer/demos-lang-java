
package webservices.calculator.service.jaxws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "invokeOperationResponse", namespace = "http://service.calculator/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "invokeOperationResponse", namespace = "http://service.calculator/")
public class InvokeOperationResponse {

	@XmlElement(name = "return", namespace = "")
	private float vreturn;

	/**
	 * @return returns float
	 */
	public float getReturn() {
		return vreturn;
	}

	/**
	 * @param vreturn the value for the vreturn property
	 */
	public void setReturn(float ireturn) {
		vreturn = ireturn;
	}

}

package servlets.s09_tag_ext_sol;

import java.io.IOException;

import jakarta.servlet.jsp.tagext.TagSupport;

@SuppressWarnings("serial")
public class HelloWorldTag extends TagSupport {
	public int doStartTag() {
		try {
			pageContext.getOut().println("Hello world from Tag!");
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		return SKIP_BODY;
	}
}

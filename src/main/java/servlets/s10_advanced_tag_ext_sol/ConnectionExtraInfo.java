package servlets.s10_advanced_tag_ext_sol;

import jakarta.servlet.jsp.tagext.TagData;
import jakarta.servlet.jsp.tagext.TagExtraInfo;
import jakarta.servlet.jsp.tagext.VariableInfo;

public class ConnectionExtraInfo extends TagExtraInfo {

	public VariableInfo[] getVariableInfo(TagData data) {
		VariableInfo conInfo = new VariableInfo("connection",
				"java.sql.Connection", true, VariableInfo.AT_END);
		VariableInfo[] vars = {
				conInfo
		};
		return vars;
	}

}

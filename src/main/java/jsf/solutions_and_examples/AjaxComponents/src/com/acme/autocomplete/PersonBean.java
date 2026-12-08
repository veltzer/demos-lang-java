package jsf.solutions_and_examples.AjaxComponents.src.com.acme.autocomplete;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("person")
@SessionScoped
public class PersonBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String name;
	private String[] availableNames = {
			"Ran", "Ron", "Ronald", "Randolf", "Rafael", "Romeo"
	};

	public String getName() {
		return name;
	}

	public void setName(String iname) {
		name = iname;
	}

	/**
	 * The completion method of an autocomplete field: the names that start
	 * with what the user typed so far.
	 */
	public List<String> completeName(String prefix) {
		List<String> completions = new ArrayList<>();
		if (prefix == null || prefix.isEmpty()) {
			return completions;
		}
		for (String availableName : availableNames) {
			if (availableName.startsWith(prefix)) {
				completions.add(availableName);
			}
		}
		return completions;
	}
}

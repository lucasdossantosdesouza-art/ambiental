package org.javers.core.metamodel.object;

public class CustomEnumeratorContext implements EnumeratorContext {
	private String path = "";

	@Override
	public String getPath() {
		return path;
	}
	
	public void setPath(String path) {
		this.path = path;
	}

}

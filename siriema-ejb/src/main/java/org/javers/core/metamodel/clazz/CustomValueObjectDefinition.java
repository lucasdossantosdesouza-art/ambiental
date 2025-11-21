package org.javers.core.metamodel.clazz;

import java.util.Arrays;

public class CustomValueObjectDefinition extends ValueObjectDefinition {

	public CustomValueObjectDefinition(Class<?> valueObjectClass) {
		super(valueObjectClass, Arrays.asList("id"));
	}

}

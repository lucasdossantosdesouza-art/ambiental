package br.gov.ms.sgi.crud.customizer;

import org.eclipse.persistence.config.DescriptorCustomizer;
import org.eclipse.persistence.descriptors.ClassDescriptor;

public class JPAInheritanceCustomizer implements DescriptorCustomizer {
	@Override
	public void customize(ClassDescriptor descriptor) throws Exception {
		descriptor.getInheritancePolicy().setShouldReadSubclasses(false);
	}
}
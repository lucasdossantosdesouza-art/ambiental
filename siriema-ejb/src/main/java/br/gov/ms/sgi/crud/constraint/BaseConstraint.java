package br.gov.ms.sgi.crud.constraint;


import java.lang.annotation.Annotation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.apache.log4j.Logger;

public abstract class BaseConstraint<A extends Annotation, T> implements ConstraintValidator<A, T> {
	
	protected static final Logger log = Logger.getRootLogger();
	
	@Override
	public void initialize(A constraint) {
		
	}

	@Override
	public boolean isValid(T value, ConstraintValidatorContext context) {
		
		if (value == null) {
			return true;
		}

		return validate(value);
	}

	/**
	 * Para implementação das regras de validação
	 * @param value para validação
	 * @return true para valores válidos
	 */
	public boolean validate(T value) {
		return false;
	}
	
}

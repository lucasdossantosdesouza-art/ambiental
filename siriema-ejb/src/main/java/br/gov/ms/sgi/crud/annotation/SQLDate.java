package br.gov.ms.sgi.crud.annotation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import br.gov.ms.sgi.crud.constraint.SQLDateConstraint;

@Constraint(validatedBy = SQLDateConstraint.class)
@Target(FIELD)
@Retention(RUNTIME)
public @interface SQLDate {
	String message() default "A data informada não é válida.";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

}

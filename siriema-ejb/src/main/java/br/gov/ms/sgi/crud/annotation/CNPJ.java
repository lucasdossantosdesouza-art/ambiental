package br.gov.ms.sgi.crud.annotation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;
import javax.validation.ReportAsSingleViolation;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import br.gov.ms.sgi.crud.constraint.CNPJConstraint;

@ReportAsSingleViolation
@Size(min = 18, max = 18)
@Pattern(regexp = "^\\d{2}\\.\\d{3}\\.\\d{3}\\/\\d{4}-\\d{2}$")
@Constraint(validatedBy = CNPJConstraint.class)
@Target(FIELD)
@Retention(RUNTIME)
public @interface CNPJ {
	String message() default "O CNPJ informado não é válido.";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

}

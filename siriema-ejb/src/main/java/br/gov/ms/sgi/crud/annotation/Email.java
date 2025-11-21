package br.gov.ms.sgi.crud.annotation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;
import javax.validation.ReportAsSingleViolation;
import javax.validation.constraints.Pattern;

@ReportAsSingleViolation
@Pattern(regexp = "^[\\w-]+(\\.[\\w-]+)*@([\\w-]+\\.)+[a-zA-Z]{2,7}$")
@Constraint(validatedBy = {})
@Target(FIELD)
@Retention(RUNTIME)
public @interface Email {

	String message() default "O e-mail informado não é válido.";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

}
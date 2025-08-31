package org.o7planning.sbi18n.valiator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;



@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {FileNotNullValidator.class}) 
public @interface FileNotNull {
	String message() default "Not empty file image";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
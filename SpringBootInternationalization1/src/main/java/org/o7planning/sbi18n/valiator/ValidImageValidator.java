package org.o7planning.sbi18n.valiator;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidImageValidator implements ConstraintValidator<ValidImage, MultipartFile> {

	private String[] types;

    @Override
    public void initialize(ValidImage validImage) {
        this.types = validImage.type();
    }
    
	@Override
	public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
		
		Boolean bl = false;

		if(value.getOriginalFilename().isEmpty()) {
			bl = true;
		}
		for (String type : types) {
			if(type.equals(value.getContentType())) {
				return true;
			}
		}
		
		return bl;
	}
	
}
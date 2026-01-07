package com.goldencity.notes.api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.util.StringUtils;

public class AtLeastOneNotBlankValidator
    implements ConstraintValidator<AtLeastOneNotBlank, Object> {
  private String[] fields;

  @Override
  public void initialize(AtLeastOneNotBlank constraintAnnotation) {
    this.fields = constraintAnnotation.fields();
  }

  @Override
  public boolean isValid(Object value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    BeanWrapperImpl beanWrapper = new BeanWrapperImpl(value);
    for (String field : fields) {
      Object fieldValue = beanWrapper.getPropertyValue(field);
      if (fieldValue instanceof String && StringUtils.hasText((String) fieldValue)) {
        return true;
      }
      if (!(fieldValue instanceof String) && fieldValue != null) {
        return true;
      }
    }
    return false;
  }
}


package com.goldencity.notes.exception;

import java.time.Instant;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiError {
  private Instant timestamp;
  private int status;
  private String error;
  private String message;
  private String path;
  private List<ApiFieldError> fieldErrors;
}


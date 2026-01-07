package com.goldencity.notes.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Request to create a note.")
public class NoteCreateRequest {
  @NotBlank(message = "title is required")
  @Size(min = 3, max = 100, message = "title must be between 3 and 100 characters")
  @Schema(example = "Buy groceries")
  private String title;

  @NotBlank(message = "content is required")
  @Size(min = 1, max = 2000, message = "content must be between 1 and 2000 characters")
  @Schema(example = "Milk, eggs, coffee")
  private String content;
}


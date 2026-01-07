package com.goldencity.notes.api.dto;

import com.goldencity.notes.api.validation.AtLeastOneNotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AtLeastOneNotBlank(fields = {"title", "content"}, message = "at least one field must be provided")
@Schema(description = "Request to update a note.")
public class NoteUpdateRequest {
  @Size(min = 3, max = 100, message = "title must be between 3 and 100 characters")
  @Pattern(regexp = ".*\\S.*", message = "title must not be blank")
  @Schema(example = "Weekend groceries", nullable = true)
  private String title;

  @Size(min = 1, max = 2000, message = "content must be between 1 and 2000 characters")
  @Pattern(regexp = ".*\\S.*", message = "content must not be blank")
  @Schema(example = "Milk, eggs, coffee, bread", nullable = true)
  private String content;
}


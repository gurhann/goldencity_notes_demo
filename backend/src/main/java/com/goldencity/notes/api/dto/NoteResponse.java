package com.goldencity.notes.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "Note response payload.")
public class NoteResponse {
  @Schema(example = "1")
  private Long id;

  @Schema(example = "Buy groceries")
  private String title;

  @Schema(example = "Milk, eggs, coffee")
  private String content;

  @Schema(example = "2025-01-01T12:00:00Z")
  private Instant createdAt;

  @Schema(example = "2025-01-01T12:05:00Z")
  private Instant updatedAt;
}

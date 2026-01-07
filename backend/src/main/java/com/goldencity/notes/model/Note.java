package com.goldencity.notes.model;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Note {
  private Long id;
  private String title;
  private String content;
  private Instant createdAt;
  private Instant updatedAt;
}

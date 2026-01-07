package com.goldencity.notes.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.goldencity.notes.api.dto.NoteCreateRequest;
import com.goldencity.notes.api.dto.NoteResponse;
import com.goldencity.notes.api.dto.NoteUpdateRequest;
import com.goldencity.notes.exception.BadRequestException;
import com.goldencity.notes.exception.NotFoundException;
import com.goldencity.notes.model.Note;
import com.goldencity.notes.repository.NoteRepository;
import java.time.Instant;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NoteServiceImplTest {
  @Mock private NoteRepository noteRepository;

  @InjectMocks private NoteServiceImpl noteService;

  @Test
  void createPersistsAndReturnsResponse() {
    NoteCreateRequest request = new NoteCreateRequest();
    request.setTitle("Title");
    request.setContent("Content");

    when(noteRepository.save(any(Note.class)))
        .thenAnswer(
            invocation -> {
              Note note = invocation.getArgument(0);
              note.setId(1L);
              note.setCreatedAt(Instant.now());
              note.setUpdatedAt(Instant.now());
              return note;
            });

    NoteResponse response = noteService.create(request);

    assertThat(response.getId()).isEqualTo(1L);
    assertThat(response.getTitle()).isEqualTo("Title");
    assertThat(response.getContent()).isEqualTo("Content");
    assertThat(response.getCreatedAt()).isNotNull();
    assertThat(response.getUpdatedAt()).isNotNull();
  }

  @Test
  void getThrowsWhenMissing() {
    when(noteRepository.findById(1L)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> noteService.get(1L)).isInstanceOf(NotFoundException.class);
  }

  @Test
  void updateRejectsBlankPayload() {
    Note existing =
        Note.builder().id(1L).title("Old").content("Old").createdAt(Instant.now()).build();
    when(noteRepository.findById(1L)).thenReturn(Optional.of(existing));

    NoteUpdateRequest request = new NoteUpdateRequest();
    request.setTitle("   ");
    request.setContent("");

    assertThatThrownBy(() -> noteService.update(1L, request))
        .isInstanceOf(BadRequestException.class);
  }
}


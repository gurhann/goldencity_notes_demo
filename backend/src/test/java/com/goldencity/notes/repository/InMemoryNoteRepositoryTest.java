package com.goldencity.notes.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.goldencity.notes.model.Note;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;

class InMemoryNoteRepositoryTest {
  private final InMemoryNoteRepository repository = new InMemoryNoteRepository();

  @Test
  void saveAssignsIdAndFindsById() {
    Note note = Note.builder().title("Title").content("Content").createdAt(Instant.now()).build();

    Note saved = repository.save(note);

    assertThat(saved.getId()).isNotNull();
    assertThat(repository.findById(saved.getId())).contains(saved);
  }

  @Test
  void findAllReturnsSortedById() {
    Note first = repository.save(Note.builder().title("A").content("A").build());
    Note second = repository.save(Note.builder().title("B").content("B").build());

    List<Note> notes = repository.findAll();

    assertThat(notes).hasSize(2);
    assertThat(notes.get(0).getId()).isLessThan(notes.get(1).getId());
    assertThat(notes).containsExactly(first, second);
  }

  @Test
  void deleteByIdRemovesNote() {
    Note saved = repository.save(Note.builder().title("A").content("A").build());

    assertThat(repository.deleteById(saved.getId())).isTrue();
    assertThat(repository.deleteById(saved.getId())).isFalse();
  }
}


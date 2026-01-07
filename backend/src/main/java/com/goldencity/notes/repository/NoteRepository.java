package com.goldencity.notes.repository;

import com.goldencity.notes.model.Note;
import java.util.List;
import java.util.Optional;

public interface NoteRepository {
  Note save(Note note);

  Optional<Note> findById(Long id);

  List<Note> findAll();

  boolean deleteById(Long id);
}

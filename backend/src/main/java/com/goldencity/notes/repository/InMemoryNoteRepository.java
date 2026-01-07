package com.goldencity.notes.repository;

import com.goldencity.notes.model.Note;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryNoteRepository implements NoteRepository {
  private final ConcurrentHashMap<Long, Note> notesById = new ConcurrentHashMap<>();
  private final AtomicLong idSequence = new AtomicLong(0);

  @Override
  public Note save(Note note) {
    if (note.getId() == null) {
      note.setId(idSequence.incrementAndGet());
    }
    notesById.put(note.getId(), note);
    return note;
  }

  @Override
  public Optional<Note> findById(Long id) {
    return Optional.ofNullable(notesById.get(id));
  }

  @Override
  public List<Note> findAll() {
    List<Note> notes = new ArrayList<>(notesById.values());
    notes.sort(Comparator.comparing(Note::getId));
    return notes;
  }

  @Override
  public boolean deleteById(Long id) {
    return notesById.remove(id) != null;
  }
}

package com.goldencity.notes.service;

import com.goldencity.notes.api.dto.NoteCreateRequest;
import com.goldencity.notes.api.dto.NoteResponse;
import com.goldencity.notes.api.dto.NoteUpdateRequest;
import com.goldencity.notes.exception.BadRequestException;
import com.goldencity.notes.exception.NotFoundException;
import com.goldencity.notes.model.Note;
import com.goldencity.notes.repository.NoteRepository;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class NoteServiceImpl implements NoteService {
  private final NoteRepository noteRepository;

  @Override
  public NoteResponse create(NoteCreateRequest request) {
    String title = normalize(request.getTitle());
    String content = normalize(request.getContent());
    Instant now = Instant.now();
    Note note =
        Note.builder().title(title).content(content).createdAt(now).updatedAt(now).build();
    Note saved = noteRepository.save(note);
    log.info("Created note id={}", saved.getId());
    return toResponse(saved);
  }

  @Override
  public List<NoteResponse> list() {
    return noteRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
  }

  @Override
  public NoteResponse get(Long id) {
    Note note =
        noteRepository.findById(id).orElseThrow(() -> new NotFoundException("Note not found"));
    return toResponse(note);
  }

  @Override
  public NoteResponse update(Long id, NoteUpdateRequest request) {
    Note existing =
        noteRepository.findById(id).orElseThrow(() -> new NotFoundException("Note not found"));

    String title = normalize(request.getTitle());
    String content = normalize(request.getContent());
    if (title == null && content == null) {
      throw new BadRequestException("At least one field must be provided");
    }

    if (title != null) {
      existing.setTitle(title);
    }
    if (content != null) {
      existing.setContent(content);
    }
    existing.setUpdatedAt(Instant.now());

    Note saved = noteRepository.save(existing);
    log.info("Updated note id={}", saved.getId());
    return toResponse(saved);
  }

  @Override
  public void delete(Long id) {
    if (!noteRepository.deleteById(id)) {
      throw new NotFoundException("Note not found");
    }
    log.info("Deleted note id={}", id);
  }

  private String normalize(String value) {
    if (!StringUtils.hasText(value)) {
      return null;
    }
    return value.trim();
  }

  private NoteResponse toResponse(Note note) {
    return new NoteResponse(
        note.getId(), note.getTitle(), note.getContent(), note.getCreatedAt(), note.getUpdatedAt());
  }
}

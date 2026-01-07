package com.goldencity.notes.service;

import com.goldencity.notes.api.dto.NoteCreateRequest;
import com.goldencity.notes.api.dto.NoteResponse;
import com.goldencity.notes.api.dto.NoteUpdateRequest;
import java.util.List;

public interface NoteService {
  NoteResponse create(NoteCreateRequest request);

  List<NoteResponse> list();

  NoteResponse get(Long id);

  NoteResponse update(Long id, NoteUpdateRequest request);

  void delete(Long id);
}


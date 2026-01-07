package com.goldencity.notes.api;

import com.goldencity.notes.service.NoteService;
import com.goldencity.notes.api.dto.NoteCreateRequest;
import com.goldencity.notes.api.dto.NoteResponse;
import com.goldencity.notes.api.dto.NoteUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notes")
@Validated
@RequiredArgsConstructor
@Tag(name = "Notes", description = "CRUD operations for notes.")
public class NotesController {
  private final NoteService noteService;

  @Operation(summary = "Create a new note.")
  @ApiResponses({
    @ApiResponse(responseCode = "201", description = "Note created"),
    @ApiResponse(responseCode = "400", description = "Validation error")
  })
  @PostMapping
  public ResponseEntity<NoteResponse> create(@Valid @RequestBody NoteCreateRequest body) {
    NoteResponse created = noteService.create(body);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @Operation(summary = "List all notes.")
  @ApiResponse(responseCode = "200", description = "List of notes")
  @GetMapping
  public List<NoteResponse> list() {
    return noteService.list();
  }

  @Operation(summary = "Get a note by id.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Note found"),
    @ApiResponse(responseCode = "404", description = "Note not found")
  })
  @GetMapping("/{id}")
  public NoteResponse get(@PathVariable @Positive Long id) {
    return noteService.get(id);
  }

  @Operation(summary = "Update an existing note.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Note updated"),
    @ApiResponse(responseCode = "400", description = "Validation error"),
    @ApiResponse(responseCode = "404", description = "Note not found")
  })
  @PutMapping("/{id}")
  public NoteResponse update(
      @PathVariable @Positive Long id, @Valid @RequestBody NoteUpdateRequest body) {
    return noteService.update(id, body);
  }

  @Operation(summary = "Delete a note.")
  @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Note deleted"),
    @ApiResponse(responseCode = "404", description = "Note not found")
  })
  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable @Positive Long id) {
    noteService.delete(id);
  }
}

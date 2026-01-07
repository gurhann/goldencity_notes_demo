package com.goldencity.notes.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.goldencity.notes.api.dto.NoteCreateRequest;
import com.goldencity.notes.api.dto.NoteResponse;
import com.goldencity.notes.exception.GlobalExceptionHandler;
import com.goldencity.notes.service.NoteService;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(NotesController.class)
@Import(GlobalExceptionHandler.class)
class NotesControllerTest {
  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;

  @MockBean private NoteService noteService;

  @Test
  void listReturnsNotes() throws Exception {
    NoteResponse note =
        new NoteResponse(1L, "Title", "Content", Instant.now(), Instant.now());
    when(noteService.list()).thenReturn(List.of(note));

    mockMvc
        .perform(get("/notes"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(1L))
        .andExpect(jsonPath("$[0].title").value("Title"));
  }

  @Test
  void createRejectsInvalidPayload() throws Exception {
    mockMvc
        .perform(post("/notes").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.fieldErrors").isArray());
  }

  @Test
  void createReturns201() throws Exception {
    NoteCreateRequest request = new NoteCreateRequest();
    request.setTitle("Title");
    request.setContent("Content");

    NoteResponse response =
        new NoteResponse(1L, "Title", "Content", Instant.now(), Instant.now());
    when(noteService.create(any(NoteCreateRequest.class))).thenReturn(response);

    mockMvc
        .perform(
            post("/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.id").value(1L));
  }

  @Test
  void deleteReturns204() throws Exception {
    mockMvc.perform(delete("/notes/1")).andExpect(status().isNoContent());
  }
}


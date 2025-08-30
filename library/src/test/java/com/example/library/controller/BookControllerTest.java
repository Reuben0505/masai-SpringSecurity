package com.example.library.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "STUDENT")
    public void studentCanViewBooks() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/list"));
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    public void studentCanReserveBook() throws Exception {
        mockMvc.perform(post("/books/1/reserve"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books"));
    }

    @Test
    @WithMockUser(roles = "LIBRARIAN")
    public void librarianCanAddBook() throws Exception {
        mockMvc.perform(post("/books")
                        .param("title", "Test Book")
                        .param("author", "Test Author")
                        .param("isbn", "123-456-789"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    public void studentCannotAddBook() throws Exception {
        mockMvc.perform(post("/books")
                        .param("title", "Test Book")
                        .param("author", "Test Author")
                        .param("isbn", "123-456-789"))
                .andExpect(status().isForbidden());
    }
}
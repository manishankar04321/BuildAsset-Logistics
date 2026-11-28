
package com.buildasset.contractor.controller;

import com.buildasset.contractor.entity.Contractor;
import com.buildasset.contractor.service.ContractorService;
import com.buildasset.contractor.exception.ResourceNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContractorController.class)
class ContractorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ContractorService service;

    private Contractor createContractor() {
        Contractor contractor = new Contractor();
        contractor.setName("Mani");
        contractor.setEmail("mani@gmail.com");
        contractor.setPhone("9876543210");
        contractor.setCompany("ABC Constructions");
        return contractor;
    }

    // 1. Positive: Create Contractor
    @Test
    void testCreateContractor() throws Exception {
        Contractor contractor = createContractor();

        when(service.createContractor(any(Contractor.class)))
                .thenReturn(contractor);

        mockMvc.perform(post("/contractors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(contractor)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mani"));
    }

    // 2. Positive: Get All Contractors
    @Test
    void testGetAllContractors() throws Exception {
        when(service.getAllContractors())
                .thenReturn(List.of(createContractor()));

        mockMvc.perform(get("/contractors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Mani"));
    }

    // 3. Positive: Get Contractor By ID
    @Test
    void testGetContractorById() throws Exception {
        when(service.getContractorById(1L))
                .thenReturn(createContractor());

        mockMvc.perform(get("/contractors/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mani"));
    }

    // 4. Positive: Update Contractor
    @Test
    void testUpdateContractor() throws Exception {
        Contractor contractor = createContractor();
        contractor.setName("Updated Mani");

        when(service.updateContractor(eq(1L), any(Contractor.class)))
                .thenReturn(contractor);

        mockMvc.perform(put("/contractors/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(contractor)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Mani"));
    }

    // 5. Positive: Delete Contractor
    @Test
    void testDeleteContractor() throws Exception {
        mockMvc.perform(delete("/contractors/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Contractor deleted successfully"));

        verify(service).deleteContractor(1L);
    }

    // 6. Negative: Contractor Not Found
    @Test
    void testGetContractorNotFound() throws Exception {
        when(service.getContractorById(99L))
                .thenThrow(new ResourceNotFoundException(
                        "Contractor not found with ID: 99"));

        mockMvc.perform(get("/contractors/99"))
                .andExpect(status().isNotFound());
    }

    // 7. Negative: Empty Request Body
    @Test
    void testCreateContractorWithEmptyBody() throws Exception {
        mockMvc.perform(post("/contractors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""))
                .andExpect(status().isBadRequest());
    }
}

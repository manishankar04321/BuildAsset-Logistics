
package com.buildasset.contractor.service;

import com.buildasset.contractor.entity.Contractor;
import com.buildasset.contractor.exception.ResourceNotFoundException;
import com.buildasset.contractor.repository.ContractorRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContractorServiceTest {

    @Mock
    private ContractorRepository repository;

    @InjectMocks
    private ContractorService service;

    private Contractor createContractor() {
        Contractor contractor = new Contractor();
        contractor.setName("Mani");
        contractor.setEmail("mani@gmail.com");
        contractor.setPhone("9876543210");
        contractor.setCompany("ABC Constructions");
        return contractor;
    }

    @Test
    void testCreateContractor() {
        Contractor contractor = createContractor();

        when(repository.save(contractor)).thenReturn(contractor);

        Contractor result = service.createContractor(contractor);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Mani");
        verify(repository).save(contractor);
    }

    @Test
    void testGetAllContractors() {
        when(repository.findAll())
                .thenReturn(List.of(createContractor()));

        List<Contractor> result = service.getAllContractors();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Mani");
    }

    @Test
    void testGetContractorById() {
        Contractor contractor = createContractor();

        when(repository.findById(1L))
                .thenReturn(Optional.of(contractor));

        Contractor result = service.getContractorById(1L);

        assertThat(result.getName()).isEqualTo("Mani");
    }

    @Test
    void testGetContractorByIdNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getContractorById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Contractor not found");
    }

    @Test
    void testUpdateContractor() {
        Contractor existing = createContractor();

        Contractor updated = new Contractor();
        updated.setName("Updated Mani");
        updated.setEmail("updated@gmail.com");
        updated.setPhone("9999999999");
        updated.setCompany("XYZ Constructions");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Contractor result = service.updateContractor(1L, updated);

        assertThat(result.getName()).isEqualTo("Updated Mani");
        assertThat(result.getEmail()).isEqualTo("updated@gmail.com");
        verify(repository).save(existing);
    }

    @Test
    void testUpdateContractorNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.updateContractor(99L, createContractor()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Cannot update");
    }

    @Test
    void testDeleteContractor() {
        Contractor contractor = createContractor();

        when(repository.findById(1L))
                .thenReturn(Optional.of(contractor));

        service.deleteContractor(1L);

        verify(repository).delete(contractor);
    }

    @Test
    void testDeleteContractorNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteContractor(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Cannot delete");
    }
}

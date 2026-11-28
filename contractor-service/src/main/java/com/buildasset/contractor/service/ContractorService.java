package com.buildasset.contractor.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.contractor.entity.Contractor;
import com.buildasset.contractor.exception.ResourceNotFoundException;
import com.buildasset.contractor.repository.ContractorRepository;

@Service
public class ContractorService {

    private final ContractorRepository repository;

    public ContractorService(ContractorRepository repository) {
        this.repository = repository;
    }

    public Contractor createContractor(Contractor contractor) {
        return repository.save(contractor);
    }

    public List<Contractor> getAllContractors() {
        return repository.findAll();
    }

    public Contractor getContractorById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Contractor not found with ID: " + id));
    }

    public Contractor updateContractor(Long id, Contractor contractor) {

        Contractor existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cannot update. Contractor not found with ID: " + id));

        existing.setName(contractor.getName());
        existing.setEmail(contractor.getEmail());
        existing.setPhone(contractor.getPhone());
        existing.setCompany(contractor.getCompany());

        return repository.save(existing);
    }

    public void deleteContractor(Long id) {

        Contractor existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cannot delete. Contractor not found with ID: " + id));

        repository.delete(existing);
    }
}
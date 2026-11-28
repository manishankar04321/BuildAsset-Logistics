package com.buildasset.equipment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.equipment.entity.Equipment;
import com.buildasset.equipment.exception.ResourceNotFoundException;
import com.buildasset.equipment.repository.EquipmentRepository;

@Service
public class EquipmentService {

    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    // Create equipment
    public Equipment createEquipment(Equipment equipment) {
        return repository.save(equipment);
    }

    // Get all equipment
    public List<Equipment> getAllEquipment() {
        return repository.findAll();
    }

    // Get equipment by ID
    public Equipment getEquipmentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Equipment not found with ID: " + id));
    }

    // Update equipment
    public Equipment updateEquipment(Long id, Equipment equipment) {

        Equipment existing = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot update. Equipment not found with ID: " + id));

        existing.setName(equipment.getName());
        existing.setType(equipment.getType());
        existing.setModel(equipment.getModel());
        existing.setLocation(equipment.getLocation());
        existing.setStatus(equipment.getStatus());

        return repository.save(existing);
    }

    // Delete equipment
    public void deleteEquipment(Long id) {

        Equipment existing = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot delete. Equipment not found with ID: " + id));

        repository.delete(existing);
    }
}

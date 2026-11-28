package com.buildasset.dispatch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.dispatch.entity.Dispatch;
import com.buildasset.dispatch.exception.ResourceNotFoundException;
import com.buildasset.dispatch.repository.DispatchRepository;

@Service
public class DispatchService {

    private final DispatchRepository repository;

    public DispatchService(DispatchRepository repository) {
        this.repository = repository;
    }

    // Create dispatch
    public Dispatch createDispatch(Dispatch dispatch) {
        dispatch.setStatus("DISPATCHED");
        return repository.save(dispatch);
    }

    // Get all dispatches
    public List<Dispatch> getAllDispatches() {
        return repository.findAll();
    }

    // Get dispatch by ID
    public Dispatch getDispatchById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Dispatch not found with ID: " + id));
    }

    // Update dispatch status
    public Dispatch updateStatus(Long id, String status) {

        Dispatch dispatch = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot update status. Dispatch not found with ID: " + id));

        dispatch.setStatus(status);
        return repository.save(dispatch);
    }

    // Delete dispatch
    public void deleteDispatch(Long id) {

        Dispatch dispatch = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot delete. Dispatch not found with ID: " + id));

        repository.delete(dispatch);
    }
}

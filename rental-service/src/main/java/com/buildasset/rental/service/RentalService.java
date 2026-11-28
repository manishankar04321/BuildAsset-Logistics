package com.buildasset.rental.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.rental.entity.Rental;
import com.buildasset.rental.exception.ResourceNotFoundException;
import com.buildasset.rental.repository.RentalRepository;

@Service
public class RentalService {

    private final RentalRepository repository;

    public RentalService(RentalRepository repository) {
        this.repository = repository;
    }

    // Create rental
    public Rental createRental(Rental rental) {

        long duration = ChronoUnit.DAYS.between(
                rental.getStartDate(),
                rental.getEndDate()
        );

        rental.setDuration(duration);
        rental.setStatus("BOOKED");

        return repository.save(rental);
    }

    // Get all rentals
    public List<Rental> getAllRentals() {
        return repository.findAll();
    }

    // Get rental by ID
    public Rental getRentalById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Rental not found with ID: " + id
                    )
                );
    }

    // Update rental
    public Rental updateRental(Long id, Rental rental) {

        Rental existing = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot update. Rental not found with ID: " + id
                    )
                );

        existing.setContractorId(rental.getContractorId());
        existing.setEquipmentId(rental.getEquipmentId());
        existing.setStartDate(rental.getStartDate());
        existing.setEndDate(rental.getEndDate());

        long duration = ChronoUnit.DAYS.between(
                rental.getStartDate(),
                rental.getEndDate()
        );

        existing.setDuration(duration);

        return repository.save(existing);
    }

    // Delete rental
    public void deleteRental(Long id) {

        Rental existing = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Cannot delete. Rental not found with ID: " + id
                    )
                );

        repository.delete(existing);
    }
}

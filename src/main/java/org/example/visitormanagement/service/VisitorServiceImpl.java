package org.example.visitormanagement.service;

import org.example.visitormanagement.entity.Visitor;
import org.example.visitormanagement.exception.ResourceNotFoundException;
import org.example.visitormanagement.repository.VisitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitorServiceImpl implements VisitorService {

    private final VisitorRepository repository;

    @Override
    public Visitor createVisitor(Visitor visitor) {
        return repository.save(visitor);
    }

    @Override
    public List<Visitor> getAllVisitors() {
        return repository.findAll();
    }

    @Override
    public Visitor getVisitorById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Visitor not found with id " + id));
    }

    @Override
    public Visitor updateVisitor(Long id, Visitor visitor) {

        Visitor existing = getVisitorById(id);

        existing.setFirstName(visitor.getFirstName());
        existing.setLastName(visitor.getLastName());
        existing.setEmail(visitor.getEmail());
        existing.setPhone(visitor.getPhone());
        existing.setCompany(visitor.getCompany());
        existing.setIdCardNumber(visitor.getIdCardNumber());
        existing.setVehicleNumber(visitor.getVehicleNumber());

        return repository.save(existing);
    }

    @Override
    public void deleteVisitor(Long id) {
        Visitor visitor = getVisitorById(id);
        repository.delete(visitor);
    }

    @Override
    public List<Visitor> searchByLastName(String lastName) {
        return repository.findByLastNameContainingIgnoreCase(lastName);
    }
}

package org.example.visitormanagement.repository;

import org.example.visitormanagement.entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {

    List<Visitor> findByLastNameContainingIgnoreCase(String lastName);

    List<Visitor> findByEmailContainingIgnoreCase(String email);
}
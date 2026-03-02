package org.example.visitormanagement.service;

import org.example.visitormanagement.entity.Visitor;

import java.util.List;

public interface VisitorService {

    Visitor createVisitor(Visitor visitor);

    List<Visitor> getAllVisitors();

    Visitor getVisitorById(Long id);

    Visitor updateVisitor(Long id, Visitor visitor);

    void deleteVisitor(Long id);

    List<Visitor> searchByLastName(String lastName);
}

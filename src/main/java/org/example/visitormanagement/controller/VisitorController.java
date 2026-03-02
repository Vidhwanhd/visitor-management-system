package org.example.visitormanagement.controller;

import org.example.visitormanagement.entity.Visitor;
import org.example.visitormanagement.service.VisitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService service;

    @PostMapping
    public ResponseEntity<Visitor> create(@Valid @RequestBody Visitor visitor) {
        return ResponseEntity.ok(service.createVisitor(visitor));
    }

    @GetMapping
    public ResponseEntity<List<Visitor>> getAll() {
        return ResponseEntity.ok(service.getAllVisitors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Visitor> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getVisitorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Visitor> update(@PathVariable Long id,
                                          @Valid @RequestBody Visitor visitor) {
        return ResponseEntity.ok(service.updateVisitor(id, visitor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteVisitor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Visitor>> search(@RequestParam String lastName) {

        List<Visitor> result = service.searchByLastName(lastName);

        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(result);
    }
}

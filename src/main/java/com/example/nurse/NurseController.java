package com.example.nurse;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/nurses")
@RequiredArgsConstructor
public class NurseController {

    private final NurseService nurseService;

    @PostMapping
    public ResponseEntity<Nurse> create(@RequestBody Nurse nurse) {
        Nurse saved = nurseService.save(nurse);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Nurse>> getAll() {
        return ResponseEntity.ok(nurseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nurse> getById(@PathVariable String id) {
        return ResponseEntity.ok(nurseService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Nurse> update(@PathVariable String id, @RequestBody Nurse nurse) {
        return ResponseEntity.ok(nurseService.update(id, nurse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        nurseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

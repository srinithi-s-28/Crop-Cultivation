package com.cropmanagement.controller;

import com.cropmanagement.model.Field;
import com.cropmanagement.service.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/fields")
@CrossOrigin(origins = "*")
public class FieldRestController {

    @Autowired
    private FieldService fieldService;

    @GetMapping
    public ResponseEntity<List<Field>> getFields(HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }
        
        List<Field> fields = fieldService.getFieldsByOwner(username);
        return ResponseEntity.ok(fields);
    }

    @PostMapping
    public ResponseEntity<Field> createField(@RequestBody Field field, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }
        
        field.setOwner(username);
        Field savedField = fieldService.saveField(field);
        return ResponseEntity.ok(savedField);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Field> getField(@PathVariable Long id, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }

        Field field = fieldService.getFieldById(id);
        if (field == null || !field.getOwner().equals(username)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(field);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Field> updateField(@PathVariable Long id, @RequestBody Field field, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }

        Field existingField = fieldService.getFieldById(id);
        if (existingField == null || !existingField.getOwner().equals(username)) {
            return ResponseEntity.notFound().build();
        }

        field.setId(id);
        field.setOwner(username);
        Field updatedField = fieldService.saveField(field);
        return ResponseEntity.ok(updatedField);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteField(@PathVariable Long id, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }

        Field field = fieldService.getFieldById(id);
        if (field == null || !field.getOwner().equals(username)) {
            return ResponseEntity.notFound().build();
        }

        fieldService.deleteField(id);
        return ResponseEntity.ok().build();
    }
}
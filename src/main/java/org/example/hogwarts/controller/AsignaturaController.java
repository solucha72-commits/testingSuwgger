package org.example.hogwarts.controller;

import org.example.hogwarts.dto.AsignaturaDTO;
import org.example.hogwarts.service.AsignaturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/asignaturas")
public class AsignaturaController {

    private final AsignaturaService asignaturaService;

    public AsignaturaController(AsignaturaService asignaturaService) {
        this.asignaturaService = asignaturaService;
    }

    @GetMapping
    public List<AsignaturaDTO> getAll() {
        return asignaturaService.findAll();
    }

    @GetMapping("/{id}")
    public AsignaturaDTO getById(@PathVariable Long id) {
        return asignaturaService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        asignaturaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
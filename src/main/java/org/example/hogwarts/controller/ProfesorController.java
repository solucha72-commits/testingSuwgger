package org.example.hogwarts.controller;

import org.example.hogwarts.dto.ProfesorDTO;
import org.example.hogwarts.service.ProfesorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    private final ProfesorService service;

    public ProfesorController(ProfesorService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProfesorDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProfesorDTO getById(@PathVariable Integer id) {
        return service.findById(id);
    }
}

package org.example.hogwarts.controller;

import org.example.hogwarts.dto.CasaDTO;
import org.example.hogwarts.service.CasaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/casas")
public class CasaController {

    private final CasaService service;

    public CasaController(CasaService service) {
        this.service = service;
    }


    @GetMapping
    public List<CasaDTO> getCasas() {
        return service.findAll();
    }


    @GetMapping("/{id}")
    public CasaDTO getCasaById(@PathVariable Long id) {
        return service.findById(id);
    }
}

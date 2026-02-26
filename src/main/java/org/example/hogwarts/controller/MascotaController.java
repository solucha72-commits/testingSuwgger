package org.example.hogwarts.controller;

import org.example.hogwarts.dto.MascotaDTO;
import org.example.hogwarts.model.Mascota;
import org.example.hogwarts.service.MascotaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @GetMapping
    public List<MascotaDTO> getAll() {
        return mascotaService.findAll();
    }

    @GetMapping("/{id}")
    public MascotaDTO getById(@PathVariable Long id) {
        return mascotaService.findById(id);
    }
}

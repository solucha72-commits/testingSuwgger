package org.example.hogwarts.controller;

import jakarta.validation.Valid;
import org.example.hogwarts.dto.EstudianteCreateDTO;
import org.example.hogwarts.dto.EstudianteDTO;
import org.example.hogwarts.dto.EstudianteUpdateDTO;
import org.example.hogwarts.model.Estudiante;
import org.example.hogwarts.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/estudiantes")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<EstudianteDTO> getAll() {
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    public EstudianteDTO getById(@PathVariable Long id) {
        return studentService.findById(id);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }



    @PostMapping
public ResponseEntity<EstudianteDTO> create(
        @Valid @RequestBody EstudianteCreateDTO dto) {

    System.out.println("=== CREATE ESTUDIANTE ===");
    System.out.println("Nombre estudiante: " + dto.getNombre());

    if (dto.getMascota() == null) {
        System.out.println("Mascota = null");
    } else {
        System.out.println("Mascota nombre = " + dto.getMascota().getNombre());
        System.out.println("Mascota especie = " + dto.getMascota().getEspecie());
    }

    EstudianteDTO creado = studentService.create(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(creado);
}

    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody EstudianteUpdateDTO dto
    ) {
        EstudianteDTO actualizado = studentService.update(id, dto);
        return ResponseEntity.ok(actualizado);
    }


}

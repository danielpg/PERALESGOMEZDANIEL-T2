package com.cibertec.semana3.controllers;

import com.cibertec.semana3.models.LibroDTO;
import com.cibertec.semana3.models.ReservaDTO;
import com.cibertec.semana3.services.ILibroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
@CrossOrigin
public class LibroController {
    private final ILibroService iLibroService;

    @GetMapping
    public ResponseEntity<List<LibroDTO>> listarLibros() {
        return ResponseEntity.ok(iLibroService.getAllLibros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> buscarLibro(@PathVariable Long id) {
        return ResponseEntity.ok(iLibroService.getLibro(id));
    }

    @PostMapping
    public ResponseEntity<LibroDTO> crearLibro(@Valid @RequestBody LibroDTO libroDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iLibroService.saveLibro(libroDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroDTO> actualizarLibro(
            @PathVariable Long id,
            @Valid @RequestBody LibroDTO libroDTO) {
        return ResponseEntity.ok(iLibroService.updateLibro(id, libroDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        iLibroService.deleteLibro(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/reservas")
    public ResponseEntity<LibroDTO> reservarLibro(
            @PathVariable Long id,
            @Valid @RequestBody ReservaDTO reservaDTO) {
        return ResponseEntity.ok(iLibroService.reservarLibro(id, reservaDTO.getCantidad()));
    }
}

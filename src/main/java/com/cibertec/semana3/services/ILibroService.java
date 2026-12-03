package com.cibertec.semana3.services;

import com.cibertec.semana3.models.LibroDTO;

import java.util.List;

public interface ILibroService {
    List<LibroDTO> getAllLibros();

    LibroDTO saveLibro(LibroDTO libroDTO);

    LibroDTO getLibro(Long id);

    LibroDTO updateLibro(Long id, LibroDTO libroDTO);

    void deleteLibro(Long id);

    LibroDTO reservarLibro(Long id, Integer cantidad);
}

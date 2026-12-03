package com.cibertec.semana3.services;

import com.cibertec.semana3.models.LibroDTO;
import com.cibertec.semana3.models.LibroEntity;
import com.cibertec.semana3.models.ReservaEntity;
import com.cibertec.semana3.repositories.ILibroRepository;
import com.cibertec.semana3.repositories.IReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibroService implements ILibroService {
    private final ObjectMapper objectMapper;
    private final ILibroRepository iLibroRepository;
    private final IReservaRepository iReservaRepository;

    @Override
    public List<LibroDTO> getAllLibros() {
        return iLibroRepository.findAll().stream()
                .map(libro -> objectMapper.convertValue(libro, LibroDTO.class))
                .toList();
    }

    @Override
    public LibroDTO saveLibro(LibroDTO libroDTO) {
        if (iLibroRepository.findByIsbn(libroDTO.getIsbn()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El ISBN ya existe");
        }
        LibroEntity libro = objectMapper.convertValue(libroDTO, LibroEntity.class);
        libro.setId(null);
        return toDTO(iLibroRepository.save(libro));
    }

    @Override
    public LibroDTO getLibro(Long id) {
        return toDTO(findLibro(id));
    }

    @Override
    public LibroDTO updateLibro(Long id, LibroDTO libroDTO) {
        LibroEntity libro = findLibro(id);
        if (iLibroRepository.findByIsbnAndIdNot(libroDTO.getIsbn(), id).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El ISBN pertenece a otro libro");
        }
        libro.setTitulo(libroDTO.getTitulo());
        libro.setAutor(libroDTO.getAutor());
        libro.setIsbn(libroDTO.getIsbn());
        libro.setStock(libroDTO.getStock());
        return toDTO(iLibroRepository.save(libro));
    }

    @Override
    public void deleteLibro(Long id) {
        iLibroRepository.delete(findLibro(id));
    }

    @Override
    @Transactional
    public LibroDTO reservarLibro(Long id, Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que cero");
        }
        LibroEntity libro = findLibro(id);
        if (libro.getStock() == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No existe stock disponible");
        }
        if (cantidad > libro.getStock()) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Stock insuficiente para la reserva");
        }
        libro.setStock(libro.getStock() - cantidad);
        iLibroRepository.save(libro);

        ReservaEntity reserva = new ReservaEntity();
        reserva.setCantidad(cantidad);
        reserva.setLibro(libro);
        iReservaRepository.save(reserva);

        return toDTO(libro);
    }

    private LibroEntity findLibro(Long id) {
        return iLibroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró el libro"));
    }

    private LibroDTO toDTO(LibroEntity libro) {
        return objectMapper.convertValue(libro, LibroDTO.class);
    }
}

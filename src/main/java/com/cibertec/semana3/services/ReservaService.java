package com.cibertec.semana3.services;

import com.cibertec.semana3.models.ReservaDTO;
import com.cibertec.semana3.models.ReservaEntity;
import com.cibertec.semana3.repositories.IReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class ReservaService implements IReservaService {
    private final IReservaRepository iReservaRepository;
    private final ObjectMapper objectMapper;

    @Override
    public ReservaDTO saveReserva(ReservaDTO reservaDTO) {
        ReservaEntity reserva = objectMapper.convertValue(reservaDTO, ReservaEntity.class);
        return objectMapper.convertValue(iReservaRepository.save(reserva), ReservaDTO.class);
    }
}

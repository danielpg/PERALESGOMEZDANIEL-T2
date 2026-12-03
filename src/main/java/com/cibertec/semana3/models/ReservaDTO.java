package com.cibertec.semana3.models;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDTO {
    private Long id;

    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    private Long libroId;
}

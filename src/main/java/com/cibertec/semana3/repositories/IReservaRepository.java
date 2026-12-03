package com.cibertec.semana3.repositories;

import com.cibertec.semana3.models.ReservaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IReservaRepository extends JpaRepository<ReservaEntity, Long> {
}

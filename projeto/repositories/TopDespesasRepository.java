package com.logica.financeira.repositories;

import com.logica.financeira.entities.TopDespesas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopDespesasRepository extends JpaRepository<TopDespesas, Long> {
}

package com.autogest.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.autogest.model.Motorista;
import com.autogest.model.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}

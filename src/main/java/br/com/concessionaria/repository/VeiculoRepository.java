package br.com.concessionaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.concessionaria.model.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long>{
	boolean existsByChassi(String chassi);
}

package br.com.concessionaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.concessionaria.model.Veiculo;
import br.com.concessionaria.model.Venda;

public interface VendaRepository extends JpaRepository<Venda, Long> {

	boolean existsByVeiculo(Veiculo veiculo);
}

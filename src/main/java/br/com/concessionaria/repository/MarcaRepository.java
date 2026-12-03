package br.com.concessionaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.concessionaria.model.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
	boolean existsByNome(String nome);
}
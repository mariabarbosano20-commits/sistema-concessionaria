package br.com.concessionaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.concessionaria.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
	boolean existsByMatricula(String matricula);
}

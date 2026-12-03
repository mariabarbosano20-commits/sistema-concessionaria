package br.com.concessionaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.concessionaria.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	boolean existsByCpf(String cpf);
	boolean existsByCnpj(String cnpj);
}

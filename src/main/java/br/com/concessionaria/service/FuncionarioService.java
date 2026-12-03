package br.com.concessionaria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.concessionaria.model.Funcionario;
import br.com.concessionaria.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	//atributo da classe
	private FuncionarioRepository funcionarioRepository;
	
	//construtor
	public FuncionarioService (FuncionarioRepository funcionarioRepository) {
		
		this.funcionarioRepository = funcionarioRepository;
		
	}
	//validações 
	public Funcionario cadastrarFuncionario(Funcionario funcionario) {
		
		if (funcionario.getMatricula() == null || funcionario.getMatricula().isBlank()) {
		    throw new RuntimeException("Informe a matricula");
		}
			if(funcionarioRepository.existsByMatricula(funcionario.getMatricula())) {
				throw new RuntimeException("Matricula já cadastrada");
				
			}
		
		return funcionarioRepository.save(funcionario);
	}
	public List<Funcionario> listarFuncionarios() {
        return funcionarioRepository.findAll();
    }
	public void excluirFuncionario(Long id) {
		// TODO Auto-generated method stub
		
	}
	public Funcionario atualizarFuncionario(Long id, Funcionario funcionario) {
		// TODO Auto-generated method stub
		return null;
	}
}

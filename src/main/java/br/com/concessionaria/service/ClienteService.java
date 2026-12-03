package br.com.concessionaria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.concessionaria.model.Cliente;
import br.com.concessionaria.repository.ClienteRepository;

@Service
public class ClienteService {

	//este é o atributo da classe 
	private ClienteRepository clienteRepository;
	
	//construtor
	public ClienteService (ClienteRepository clienteRepository) {
		
		this.clienteRepository = clienteRepository;
	}
	
	//VALIDAÇÕES 
	public Cliente cadastrarCliente(Cliente cliente) {
		
		if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new RuntimeException("Informe o nome do cliente");
        }
		if(cliente.getCpf() == null && cliente.getCnpj() == null) {
			throw new RuntimeException("Informe CPF ou CNPJ");
		}
		
		if(cliente.getCpf() != null && cliente.getCnpj() != null ) {
			throw new RuntimeException("Informe apenas CPF ou CNPJ");
		}
		if (cliente.getContato() == null || cliente.getContato().isBlank()) {
            throw new RuntimeException("Informe o contato do cliente");
        }
		if (cliente.getCpf() != null) {
		    if (clienteRepository.existsByCpf(cliente.getCpf())) {
		        throw new RuntimeException("CPF já cadastrado");
		    }
		}

		if (cliente.getCnpj() != null) {
		    if (clienteRepository.existsByCnpj(cliente.getCnpj())) {
		        throw new RuntimeException("CNPJ já cadastrado");
		    }
		}
		
		return clienteRepository.save(cliente);
		
			}
	public List<Cliente> listarClientes(){
		return clienteRepository.findAll();
	}
	public Cliente atualizarCliente(Long id, Cliente clienteAtualizado) {

	    Cliente cliente = clienteRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

	    cliente.setNome(clienteAtualizado.getNome());
	    cliente.setCpf(clienteAtualizado.getCpf());
	    cliente.setCnpj(clienteAtualizado.getCnpj());
	    cliente.setNascimento(clienteAtualizado.getNascimento());
	    cliente.setContato(clienteAtualizado.getContato());

	    return clienteRepository.save(cliente);
	}

	public void excluirCliente(Long id) {

	    if (!clienteRepository.existsById(id)) {
	        throw new RuntimeException("Cliente não encontrado");
	    }

	    clienteRepository.deleteById(id);
	}
}

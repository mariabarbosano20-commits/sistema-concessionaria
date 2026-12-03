package br.com.concessionaria.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.concessionaria.model.Cliente;
import br.com.concessionaria.service.ClienteService;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

	private ClienteService clienteService;
	
	//construtor 
	public ClienteController (ClienteService clienteService) {
		
		this.clienteService = clienteService;
	}
	@PostMapping
	public Cliente cadastrar(@RequestBody Cliente cliente) {
		return clienteService.cadastrarCliente(cliente);
	}
	@GetMapping
	public List<Cliente> listar(){
		return clienteService.listarClientes();
	}
	@PutMapping("/{id}")
	public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
	    return clienteService.atualizarCliente(id, cliente);
	}

	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id) {
	    clienteService.excluirCliente(id);
	}
}

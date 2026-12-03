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
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes;

import br.com.concessionaria.model.Veiculo;
import br.com.concessionaria.service.VeiculoService;

@RestController
@RequestMapping("/veiculos")
@JsonTypeInfo(
	    use = JsonTypeInfo.Id.NAME,
	    include = JsonTypeInfo.As.PROPERTY,
	    property = "tipo"
	)
	@JsonSubTypes({
	    @JsonSubTypes.Type(value = Carro.class, name = "CARRO"),
	    @JsonSubTypes.Type(value = Moto.class, name = "MOTO")
	})
public class VeiculoController {
	private VeiculoService veiculoService;
	
	//construtor
	public VeiculoController  (VeiculoService veiculoService) {
		
		this.veiculoService = veiculoService;
	}
	
	@PostMapping 
	public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
		return veiculoService.cadastrarVeiculo(veiculo);
	}
	@GetMapping 
	public List<Veiculo> listar(){
		return veiculoService.listarVeiculos();
	} 
	// ATUALIZAR VEÍCULO
	@PutMapping("/{id}")
	public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
	    return veiculoService.atualizarVeiculo(id, veiculo);
	}

	// EXCLUIR VEÍCULO
	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id) {
	    veiculoService.excluirVeiculo(id);
	}
}

package br.com.concessionaria.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.concessionaria.model.Marca;
import br.com.concessionaria.service.MarcaService;

@RestController
@RequestMapping("/marcas")
public class MarcaController {
	private MarcaService marcaService; 
	
	
//construtor
	public MarcaController (MarcaService marcaService) {
		
		this.marcaService = marcaService;
	}
	@PostMapping
	public Marca cadastrar(@RequestBody Marca marca) {
		return marcaService.cadastrarMarca(marca);
	}
	@GetMapping
	public List<Marca> listar(){
		return marcaService.listarMarcas();
	}
}

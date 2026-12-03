package br.com.concessionaria.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.concessionaria.model.Venda;
import br.com.concessionaria.service.VendaService;

@RestController
@RequestMapping("/vendas")
public class VendaController {

	private VendaService vendaService;
	
	//construtor
		public VendaController  (VendaService vendaService) {
			
			this.vendaService = vendaService;
		}
		
		@PostMapping 
		public Venda cadastrar(@RequestBody Venda venda) {
			return vendaService.cadastrarVenda(venda);
		}
		@GetMapping 
		public List<Venda> listar(){
			return vendaService.listarVendas();
		} 
}

package br.com.concessionaria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.concessionaria.model.Venda;
import br.com.concessionaria.repository.VeiculoRepository;
import br.com.concessionaria.repository.VendaRepository;
import jakarta.transaction.Transactional;

@Service
public class VendaService {

	private VendaRepository vendaRepository;
	private VeiculoRepository veiculoRepository;
	
	//construtor 
	public VendaService (VendaRepository vendaRepository, VeiculoRepository veiculoRepository) {
		
		this.vendaRepository = vendaRepository;
		this.veiculoRepository = veiculoRepository;
		
	}
	@Transactional
	//método resposável por cadastrar
	public Venda cadastrarVenda(Venda venda) {
		if(vendaRepository.existsByVeiculo(venda.getVeiculo())) {
			throw new RuntimeException("Carro já vendido");
		}
		if (!venda.getVeiculo().isDisponivel()) {
		    throw new RuntimeException("Veículo indisponível");
		}
		venda.getVeiculo().setDisponivel(false);{
			veiculoRepository.save(venda.getVeiculo());
		}
		
		return vendaRepository.save(venda);
	}
	public List<Venda> listarVendas(){
		return vendaRepository.findAll();
}
}

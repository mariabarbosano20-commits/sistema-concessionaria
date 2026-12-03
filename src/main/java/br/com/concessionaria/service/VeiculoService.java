package br.com.concessionaria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.concessionaria.model.Veiculo;
import br.com.concessionaria.repository.VeiculoRepository;
import br.com.concessionaria.repository.VendaRepository;

@Service
public class VeiculoService {

	private VeiculoRepository veiculoRepository;
	private VendaRepository vendaRepository;
	
	//construtor
	public VeiculoService(VeiculoRepository veiculoRepository,
            VendaRepository vendaRepository) {

		this.veiculoRepository = veiculoRepository;
		this.vendaRepository = vendaRepository;
}
	
	// Método responsável por cadastrar um novo veiculo 
	public Veiculo cadastrarVeiculo(Veiculo veiculo) {
		if(veiculoRepository.existsByChassi(veiculo.getChassi())) {
			throw new RuntimeException("Chassi já cadastrado");
		}
		return veiculoRepository.save(veiculo);
	}
	
	public List<Veiculo> listarVeiculos(){
		return veiculoRepository.findAll();
	}
	// ATUALIZAR VEÍCULO
	public Veiculo atualizarVeiculo(Long id, Veiculo atualizado) {

	    Veiculo veiculo = veiculoRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

	    if (!veiculo.getChassi().equals(atualizado.getChassi())
	            && veiculoRepository.existsByChassi(atualizado.getChassi())) {
	        throw new RuntimeException("Chassi já cadastrado");
	    }

	    veiculo.setChassi(atualizado.getChassi());
	    veiculo.setCor(atualizado.getCor());
	    veiculo.setModelo(atualizado.getModelo());
	    veiculo.setAnoFabricacao(atualizado.getAnoFabricacao());
	    veiculo.setModelo(atualizado.getAnoModelo());
	    veiculo.setPreco(atualizado.getPreco());
	    veiculo.setCambio(atualizado.getCambio());
	    veiculo.setMarca(atualizado.getMarca());

	    return veiculoRepository.save(veiculo);
	}

	// EXCLUIR VEÍCULO
	public void excluirVeiculo(Long id) {

	    Veiculo veiculo = veiculoRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

	    if (!veiculo.isDisponivel()) {
	        throw new RuntimeException("Veículo indisponível para exclusão");
	    }

	    veiculoRepository.delete(veiculo);
	}
}

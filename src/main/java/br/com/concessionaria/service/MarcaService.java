package br.com.concessionaria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.concessionaria.model.Marca;
import br.com.concessionaria.repository.MarcaRepository;


@Service
public class MarcaService {

	//este é o atributo da classe
	private MarcaRepository marcaRepository;

	//Construtor
	public MarcaService (MarcaRepository marcaRepository) {
	
	this.marcaRepository = marcaRepository;
	}
	
	   // Método responsável por cadastrar uma nova marca
	public Marca cadastrarMarca(Marca marca) {
		if (marcaRepository.existsByNome(marca.getNome())) {
			throw new RuntimeException("Marca já cadastrada");
		}
			return marcaRepository.save(marca);
}
	public List<Marca> listarMarcas() {
		return marcaRepository.findAll();
	}
}
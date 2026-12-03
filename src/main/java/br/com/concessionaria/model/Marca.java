package br.com.concessionaria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Marca {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	

//construtor
public Marca() {
	
}
public Marca(String nome) {
	this.nome = nome;
	
}
public Long getId() {
	return id;
}
//getter
public String getNome() {
	return nome;
}
//setter
public void setNome(String nome) {
	
	this.nome=nome;
	
}
}
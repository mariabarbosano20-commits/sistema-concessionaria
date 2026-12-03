package br.com.concessionaria.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String cpf;
	private String cnpj;
	private LocalDate nascimento;
	private String contato;
	
	//construtor
	public Cliente() {
		
	}
	public Cliente(String nome, String cpf, String cnpj, LocalDate nascimento) {
	    this.nome = nome;
	    this.cpf = cpf;
	    this.cnpj = cnpj;
	    this.nascimento = nascimento;
	}
	public Long getId() {
	    return id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public LocalDate getNascimento() {
		return nascimento;
	}
	public void setNascimento(LocalDate nascimento) {
		this.nascimento = nascimento;
	}
	 public String getContato() {
	        return contato;
	    }

	    public void setContato(String contato) {
	        this.contato = contato;
	    }
	
}


package br.com.concessionaria.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@JsonTypeInfo(
	    use = JsonTypeInfo.Id.NAME,
	    include = JsonTypeInfo.As.PROPERTY,
	    property = "tipo"
	)
	@JsonSubTypes({
	    @JsonSubTypes.Type(value = Carro.class, name = "CARRO"),
	    @JsonSubTypes.Type(value = Moto.class, name = "MOTO")
	})
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_veiculo")
@DiscriminatorValue("VEICULO")
public class Veiculo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false)
	private String chassi;
	private String cor;
	private String modelo;
	private int anoFabricacao;
	private String anoModelo;
	private BigDecimal preco;
	private boolean disponivel = true;
	
	@Enumerated(EnumType.STRING)
	private TipoCambio cambio;
	
	@ManyToOne
	@JoinColumn(name = "marca_id", nullable = false)
	private Marca marca;
	
	
//construtor
public Veiculo() {
	
}
public Veiculo(String chassi, String cor, String modelo, int anoFabricacao,  String anoModelo, BigDecimal preco, TipoCambio cambio, Marca marca) {
	this.chassi = chassi;
    this.cor = cor;
    this.modelo = modelo;
    this.anoFabricacao = anoFabricacao;
    this.anoModelo = anoModelo;
    this.preco = preco;
    this.cambio = cambio;
    this.marca = marca;
}

public TipoCambio getCambio() {
	return cambio;
}
public String getChassi() {
	return chassi;
}
public Long getId() {
	return id;
}
public String getModelo() {
	return modelo;
}
public int getAnoFabricacao() {
	return anoFabricacao;
}
public String getAnoModelo() {
	return anoModelo;
}
public BigDecimal getPreco() {
	return preco;
}
public void setPreco(BigDecimal preco) {
	this.preco = preco;
}
public Marca getMarca() {
	return marca;
}
public void setCor(String cor) {
	this.cor = cor;
}
public String getCor() {
	return cor;
}
public boolean isDisponivel() {
    return disponivel;
}

public void setDisponivel(boolean disponivel) {
    this.disponivel = disponivel;
}
public String exibirInformacoes() {
    return "Modelo: " + modelo +
           " | Chassi: " + chassi +
           " | Cor: " + cor +
           " | Ano: " + anoModelo +
           " | Preço: " + preco;
}
public void setMarca(Marca marca2) {
	 this.marca = marca;
	
}
public void setCambio(TipoCambio cambio2) {
	 this.cambio = cambio;
	
}
public void setChassi(String chassi2) {
	this.chassi = chassi;
	
}
public void setModelo(String i) {
	this.modelo = modelo;
	
}
public void setAnoFabricacao(int anoFabricacao2) {
	this.anoFabricacao = anoFabricacao;
	
}
}
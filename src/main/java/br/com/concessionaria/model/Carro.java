package br.com.concessionaria.model;

import java.math.BigDecimal;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CARRO")
public class Carro extends Veiculo {

    private int quantidadePortas;

    // Construtor vazio exigido pelo JPA (@Entity)
    public Carro() {
        super();
    }

    // Construtor completo aproveitando os atributos de Veiculo
    public Carro(String chassi, String cor, String modelo, int anoFabricacao, 
                 String anoModelo, BigDecimal preco, TipoCambio cambio, Marca marca, 
                 int quantidadePortas) {
        
        // Chama o construtor da classe mãe (Veiculo)
        super(chassi, cor, modelo, anoFabricacao, anoModelo, preco, cambio, marca);
        
        // Inicializa o atributo exclusivo de Carro
        this.quantidadePortas = quantidadePortas;
    }

    // Lembre-se de ter os Getters e Setters abaixo
    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }
    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() +
               " | Quantidade de portas: " + quantidadePortas;
    }
}

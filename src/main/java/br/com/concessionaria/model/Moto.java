package br.com.concessionaria.model;

import java.math.BigDecimal;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MOTO")
public class Moto extends Veiculo {

    private int cilindradas;

    public Moto() {
        super();
    }

    public Moto(String chassi, String cor, String modelo,
                int anoFabricacao, String anoModelo,
                BigDecimal preco, TipoCambio cambio,
                Marca marca, int cilindradas) {

        super(chassi, cor, modelo, anoFabricacao,
              anoModelo, preco, cambio, marca);

        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() +
               " | Cilindradas: " + cilindradas + " cc";
    }
}
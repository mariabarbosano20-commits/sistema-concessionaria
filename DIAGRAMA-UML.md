
# Diagrama UML — Sistema de Concessionária

```mermaid
classDiagram

class Veiculo {
  -Long id
  -String chassi
  -String cor
  -String modelo
  -int anoFabricacao
  -int anoModelo
  -BigDecimal preco
  -boolean disponivel
  -TipoCambio cambio
  +exibirInformacoes() String
}

class Carro {
  -int quantidadePortas
  +exibirInformacoes() String
}

class Moto {
  -int cilindradas
  +exibirInformacoes() String
}

class Marca {
  -Long id
  -String nome
}

class Cliente {
  -Long id
  -String nome
  -String cpf
  -String cnpj
  -String contato
}

class Funcionario {
  -Long id
  -String nome
  -String matricula
}

class Venda {
  -Long id
  -LocalDate dataVenda
  -BigDecimal valorVenda
}

class TipoCambio {
  <<enumeration>>
  MANUAL
  AUTOMATICO
  CVT
}

Veiculo <|-- Carro
Veiculo <|-- Moto
Marca "1" --> "0..*" Veiculo
Veiculo --> TipoCambio
Cliente "1" --> "0..*" Venda
Funcionario "1" --> "0..*" Venda
Veiculo "1" --> "0..1" Venda
```

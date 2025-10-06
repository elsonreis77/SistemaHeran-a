ProjetoHeranca

Estrutura:
- Projeto Maven (abre diretamente no IntelliJ IDEA ou NetBeans).
- Pacotes:
  - empresa:
      - Pessoa.java         -> Classe com atributos encapsulados, getters/setters e múltiplos construtores. (Atividade 2)
      - Fornecedor.java     -> Subclasse de Pessoa com atributos valorCredito e valorDivida e método obterSaldo(). (Atividade 3)
      - TesteFornecedor.java-> Programa de teste que demonstra uso de Fornecedor.
  - transporte:
      - Veiculo.java        -> Superclasse com exibirInfo(). (Atividade 4)
      - Carro.java          -> Subclasse de Veiculo com quantidadePortas.
      - Moto.java           -> Subclasse de Veiculo com cilindradas.
      - TesteVeiculo.java   -> Programa de teste que cria array de Veiculo e demonstra polimorfismo.

Como abrir:
1. No IntelliJ: File -> Open -> escolha a pasta ProjetoHeranca (contendo pom.xml). Importará como projeto Maven.
2. No NetBeans: File -> Open Project -> selecione ProjetoHeranca.

Compilação/execução via linha de comando:
- mvn compile
- mvn exec:java (se configurar plugin) ou executar as classes de teste diretamente na IDE.

Observações:
- Código escrito em Java 11.
- Arquitetura Maven facilita abertura em diversos IDEs.

package empresa;

public class TesteFornecedor {
    public static void main(String[] args) {
        Fornecedor fornecedor = new Fornecedor("Samara", "Alcindo 243", "91 98044-8888", 5000.0, 1200.0);

        System.out.println("Nome: " + fornecedor.getNome());
        System.out.println("Endereço: " + fornecedor.getEndereco());
        System.out.println("Telefone: " + fornecedor.getTelefone());
        System.out.println("Saldo disponível: R$ " + fornecedor.obterSaldo());
    }
}

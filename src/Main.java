


public class Main {

    GerenciadorDeContas gerenciador = new GerenciadorDeContas();

    public static void main(String[] args) {

        Main sistema = new Main();

        try {
            ContaBancaria conta1 =
                    new ContaBancaria("Edric", 123, 1000);

            sistema.gerenciador.cadastrarConta(123, conta1);
          sistema.gerenciador.realizarSaque(123, 1500);

            System.out.println("Saque realizado!");
            System.out.println("Titular: " + sistema.gerenciador.buscarConta(123).getTitular() );
            System.out.println("Saldo: " +  sistema.gerenciador.consultarSaldo(123) );

        } catch (SaldoInsuficienteException |
                 ContaNaoEncontradaException |
                 IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }
}

import java.util.HashMap;

public class GerenciadorDeContas {

    private HashMap<Integer, ContaBancaria> contas = new HashMap<>();

    public void cadastrarConta(int key, ContaBancaria conta) {
        if (contas.containsKey(key)) {
            throw new IllegalArgumentException(
                    "Essa conta já está registrada."
            );
        }

        contas.put(key, conta);
    }

    public ContaBancaria buscarConta(int numeroConta)
            throws ContaNaoEncontradaException {

        if (!contas.containsKey(numeroConta)) {
            throw new ContaNaoEncontradaException(
                    "Conta não encontrada."
            );
        }

        return contas.get(numeroConta);
    }

    public void realizarSaque(int key, double valor)
            throws ContaNaoEncontradaException,
            SaldoInsuficienteException {

        ContaBancaria conta = buscarConta(key);
        conta.sacar(valor);
    }

    public void realizarDeposito(int key, double valor)
            throws ContaNaoEncontradaException {

        ContaBancaria conta = buscarConta(key);
        conta.depositar(valor);
    }

    public double consultarSaldo(int key)
            throws ContaNaoEncontradaException {

        ContaBancaria conta = buscarConta(key);
        return conta.consultarSaldo();
    }
}
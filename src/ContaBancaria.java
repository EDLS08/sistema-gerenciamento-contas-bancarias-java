

    public class ContaBancaria {
        private String titular;
        private int numeroConta;
        private double saldo;

        public ContaBancaria(String titular, int numeroConta, double saldoInicial) {
            this.titular = titular;
            this.numeroConta = numeroConta;
            this.saldo = saldoInicial;
        }

        public void depositar(double valor) {
            if (valor <= 0) {
                throw new IllegalArgumentException(
                        "O valor do deposito deve ser positivo."
                );
            }

            saldo += valor;
        }

        public double sacar(double valor) throws SaldoInsuficienteException {
            if (valor <= 0) {
                throw new IllegalArgumentException(
                        "O valor do saque deve ser positivo."
                );
            }

            if (valor > saldo) {
                throw new SaldoInsuficienteException("Saldo insuficiente!");
            }

            saldo -= valor;
            return valor;
        }

        public double consultarSaldo() {
            return saldo;
        }

        public String getTitular() {
            return titular;
        }

        public int getNumeroConta() {
            return numeroConta;
        }
    }



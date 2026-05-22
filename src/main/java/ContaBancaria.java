public class ContaBancaria {

    public enum TipoConta { CORRENTE, POUPANCA }

    private final String numeroConta;
    private double saldo;
    private final TipoConta tipo;
    private final Cliente titular;

    public ContaBancaria(String numeroConta, TipoConta tipo, Cliente titular) {
        if (numeroConta == null || numeroConta.trim().isEmpty()) {
            throw new IllegalArgumentException("Número da conta não pode ser vazio.");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de conta é obrigatório.");
        }
        if (titular == null) {
            throw new IllegalArgumentException("O titular não pode ser nulo.");
        }

        this.numeroConta = numeroConta.trim();
        this.tipo        = tipo;
        this.titular     = titular;
        this.saldo       = 0.0;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero.");
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }

        if (valor < this.saldo) {
            throw new IllegalStateException("Saldo insuficiente para realizar o saque.");
        }
        this.saldo -= valor;
    }

    public void transferir(double valor, ContaBancaria destino) {
        if (destino == null) {
            throw new IllegalArgumentException("A conta de destino não pode ser nula.");
        }

        this.sacar(valor);
        destino.depositar(valor);
    }

    public double    getSaldo()       { return saldo;       }
    public String    getNumeroConta() { return numeroConta; }
    public TipoConta getTipo()        { return tipo;        }
    public Cliente   getTitular()     { return titular;     }

    @Override
    public String toString() {
        return String.format("Conta[numero=%s, tipo=%s, saldo=%.2f, titular=%s]",
                numeroConta, tipo, saldo, titular.getNome());
    }
}

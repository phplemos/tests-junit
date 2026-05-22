import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GerenciadorContas {

    private final List<ContaBancaria> contas = new ArrayList<>();

    public void adicionarConta(ContaBancaria conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta não pode ser nula.");
        }

        contas.add(conta);
    }

    public ContaBancaria buscarConta(String numeroConta) {
        return contas.stream()
                .filter(c -> c.getNumeroConta().equals(numeroConta.trim()))
                .findFirst()
                .orElse(null);
    }

    public void removerConta(String numeroConta) {
        ContaBancaria conta = buscarConta(numeroConta);
        if (conta == null) {
            throw new IllegalStateException("Conta não encontrada.");
        }
        contas.remove(conta);
    }

    public double calcularSaldoTotal() {
        return contas.stream().mapToDouble(ContaBancaria::getSaldo).sum();
    }

    public List<ContaBancaria> listarContas() {
        return Collections.unmodifiableList(contas);
    }

    public int totalDeContas() {
        return contas.size();
    }
}

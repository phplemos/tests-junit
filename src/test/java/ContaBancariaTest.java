import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da classe ContaBancaria")
class ContaBancariaTest {

    private Cliente clienteValido;

    @BeforeEach
    void setUp() {
        // Inicialize um Cliente válido para ser reutilizado nos testes desta classe
        // TODO: inicialize clienteValido
    }

    // -------------------------------------------------------------------------
    // BLOCO 5 — Validação da criação da conta
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-CB01: Número de conta em formato inválido deve ser rejeitado")
    void deveLancarExcecaoQuandoNumeroContaTiverFormatoInvalido() {
        // Detecta: Falha #6
        // Dica: use "ABC" ou "123" como número — o código aceita indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB02: Tipo de conta nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoTipoForNulo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB03: Titular nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoTitularForNulo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB04: Conta válida deve ser criada com saldo inicial zero")
    void deveCriarContaComSaldoInicialZero() {
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 6 — Operação: depositar
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-CB05: Depósito com valor positivo deve aumentar o saldo corretamente")
    void deveAumentarSaldoAposDeposito() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB06: Depósito com valor zero deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoDepositoForZero() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB07: Depósito com valor negativo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoDepositoForNegativo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB08: Depósito com valor NaN deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoDepositoForNaN() {
        // Detecta: Falha #7
        // Dica: use Double.NaN como valor — o código aceita e corrompe o saldo.
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 7 — Operação: sacar
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-CB09: Saque com valor menor que o saldo deve ser realizado com sucesso")
    void deveRealizarSaqueQuandoValorForMenorQueSaldo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB10: Saque com valor exatamente igual ao saldo deve ser permitido")
    void devePermitirSaqueComValorIgualAoSaldo() {
        // Detecta: Falha #8
        // Dica: o operador de comparação está invertido — saque igual ao saldo
        //       lança exceção indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB11: Saque com valor maior que o saldo deve lançar IllegalStateException")
    void deveLancarExcecaoQuandoSaqueExcederSaldo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB12: Saque com valor zero deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoSaqueForZero() {
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 8 — Operação: transferir
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-CB13: Transferência válida deve debitar origem e creditar destino")
    void deveAtualizarSaldosCorretamenteAposTransferencia() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB14: Transferência para a mesma conta deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoTransferenciaForParaMesmaConta() {
        // Detecta: Falha #9
        // Dica: passe a própria conta como destino — o código permite indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB15: Transferência com destino nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoDestinoForNulo() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-CB16: Transferência com saldo insuficiente deve lançar IllegalStateException")
    void deveLancarExcecaoQuandoSaldoInsuficienteParaTransferencia() {
        // TODO: implemente o teste
    }
}

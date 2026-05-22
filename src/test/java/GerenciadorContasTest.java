import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da classe GerenciadorContas")
class GerenciadorContasTest {

    private GerenciadorContas gerenciador;
    private Cliente clienteA;
    private Cliente clienteB;

    @BeforeEach
    void setUp() {
        // Inicialize o gerenciador e dois clientes válidos para reutilização
        // TODO: inicialize os campos acima
    }

    // -------------------------------------------------------------------------
    // BLOCO 9 — Operação: adicionarConta
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-G01: Adicionar conta válida deve incrementar o total de contas")
    void deveIncrementarTotalAoAdicionarContaValida() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G02: Adicionar conta nula deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoContaAdicionadaForNula() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G03: Adicionar conta com número duplicado deve lançar IllegalStateException")
    void deveLancarExcecaoQuandoNumeroDaContaJaExistir() {
        // Detecta: Falha #10
        // Dica: adicione duas contas com o mesmo número — o código aceita indevidamente.
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 10 — Operação: buscarConta
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-G04: Busca por número existente deve retornar a conta correta")
    void deveRetornarContaQuandoNumeroExistir() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G05: Busca por número inexistente deve retornar null")
    void deveRetornarNullQuandoNumeroNaoExistir() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G06: Busca com número nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoBuscaForFeitaComNulo() {
        // Detecta: Falha #11
        // Dica: passe null para buscarConta() — o código lança NullPointerException
        //       em vez de IllegalArgumentException.
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 11 — Operação: removerConta
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-G07: Remoção de conta com saldo zero deve ter sucesso")
    void deveRemoverContaComSaldoZero() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G08: Remoção de conta com saldo positivo deve lançar IllegalStateException")
    void deveLancarExcecaoAoRemoverContaComSaldoPositivo() {
        // Detecta: Falha #12
        // Dica: deposite um valor e tente remover — o código permite indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G09: Remoção de conta inexistente deve lançar IllegalStateException")
    void deveLancarExcecaoAoRemoverContaInexistente() {
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 12 — Operação: calcularSaldoTotal
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-G10: Saldo total sem contas cadastradas deve ser 0.0")
    void deveRetornarZeroQuandoNaoHouverContas() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-G11: Saldo total deve refletir a soma correta de todas as contas")
    void deveCalcularSaldoTotalCorretamente() {
        // TODO: implemente o teste
    }
}

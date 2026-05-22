import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da classe Cliente")
class ClienteTest {

    // Utilize @BeforeEach para inicializar dados reutilizáveis entre os testes
    // Exemplo: CPF válido, e-mail válido e nome válido para compor cenários

    // -------------------------------------------------------------------------
    // BLOCO 1 — Validação do campo: nome
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-C01: Nome nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoNomeForNulo() {
        // O código lança NullPointerException em vez de IllegalArgumentException.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C02: Nome vazio deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoNomeForVazio() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C03: Nome com menos de 3 caracteres deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoNomeTiverMenosDeTresCaracteres() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C04: Nome com caracteres especiais deve ser rejeitado")
    void deveLancarExcecaoQuandoNomeContiversCaracteresEspeciais() {
        // Detecta: Falha #2
        // Dica: tente criar um Cliente com nome "Jo@o 123" — o código aceita indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C05: Nome válido deve criar o cliente com sucesso")
    void deveCriarClienteComNomeValido() {
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 2 — Validação do campo: cpf
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-C06: CPF nulo deve lançar IllegalArgumentException")
    void deveLancarExcecaoQuandoCpfForNulo() {
        // TODO: implemente o teste
    }

    @ParameterizedTest
    @ValueSource(strings = {"123", "1234567890", "123456789012"})
    @DisplayName("CT-C07: CPF com quantidade incorreta de dígitos deve ser rejeitado")
    void deveLancarExcecaoQuandoCpfTiverQuantidadeIncorretaDeDigitos(String cpfInvalido) {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C08: CPF com dígitos todos iguais deve ser rejeitado")
    void deveLancarExcecaoQuandoCpfTiverDigitosRepetidos() {
        // Detecta: Falha #4
        // Dica: use "00000000000" ou "11111111111" — o código aceita indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C09: CPF com máscara deve ser aceito e normalizado")
    void deveAceitarCpfComMascara() {
        // Dica: CPF no formato "123.456.789-01" deve ser aceito e armazenado
        //       como "12345678901" após remoção da máscara.
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 3 — Validação do campo: email
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-C10: E-mail sem @ deve ser rejeitado")
    void deveLancarExcecaoQuandoEmailNaoTiverArroba() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C11: E-mail com espaço no meio deve ser rejeitado")
    void deveLancarExcecaoQuandoEmailTiverEspacoNoMeio() {
        // Detecta: Falha #5
        // Dica: use "jo ao@email.com" — a regex atual permite espaços indevidamente.
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C12: E-mail válido deve ser aceito e convertido para minúsculas")
    void deveAceitarEmailValidoEConverterParaMinusculas() {
        // TODO: implemente o teste
    }

    // -------------------------------------------------------------------------
    // BLOCO 4 — Validação do campo: idade
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("CT-C13: Idade 17 (abaixo do mínimo) deve ser rejeitada")
    void deveLancarExcecaoQuandoIdadeForMenorQueDezoito() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C14: Idade 18 (valor mínimo) deve ser aceita")
    void deveAceitarIdadeIgualADezoito() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C15: Idade 120 (valor máximo) deve ser aceita")
    void deveAceitarIdadeIgualACemVinte() {
        // TODO: implemente o teste
    }

    @Test
    @DisplayName("CT-C16: Idade 121 (acima do máximo) deve ser rejeitada")
    void deveLancarExcecaoQuandoIdadeUltrapassarCemVinte() {
        // Detecta: Falha #3
        // Dica: o código não verifica o limite máximo — idade 999 é aceita indevidamente.
        // TODO: implemente o teste
    }
}

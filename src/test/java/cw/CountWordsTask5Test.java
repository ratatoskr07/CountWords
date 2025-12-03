package cw;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

/**
 * COBERTURA DE CONDIÇÕES
 * Testes automatizados para o programa CountWords
 * Baseado em critérios de cobertura de condições.
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * 10/10 TESTES
 *
 */
public class CountWordsTask5Test
{

    private CountWords cw;

    @Before
    public void setUp() {
        cw = new CountWords();
    }

    /**
     * CT-A1 — !Character.isLetter(c) = verdadeiro
     * Objetivo: validar incremento quando caractere delimitador não é letra.
     * Entrada: "as."
     * Saída esperada: 1
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_CT_A1_NonLetterDelimiter() {
        assertEquals(1, cw.count("as."));
    }

    /**
     * CT-A2 — !Character.isLetter(c) = falso
     * Objetivo: garantir que nenhum incremento ocorra quando todos os caracteres forem letras.
     * Entrada: "asb"
     * Saída esperada: 0
     */
    @Test
    public void test_CT_A2_LettersOnly() {
        assertEquals(0, cw.count("asb"));
    }

    /**
     * CT-B1 — last == 's' = verdadeiro
     * Objetivo: validar condição com último caractere sendo 's' antes do delimitador.
     * Entrada: "as "
     * Saída esperada: 1
     */
    @Test
    public void test_CT_B1_LastIsS() {
        assertEquals(1, cw.count("as "));
    }

    /**
     * CT-B2 — last == 's' = falso
     * Objetivo: garantir caminho onde last não é 's'.
     * Entrada: "ar "
     * Saída esperada: 1
     */
    @Test
    public void test_CT_B2_LastIsNotS() {
        assertEquals(1, cw.count("ar "));
    }

    /**
     * CT-C1 — last == 'r' = verdadeiro
     * Objetivo: validar condição verdadeira para last='r' antes do delimitador.
     * Entrada: "car "
     * Saída esperada: 1
     */
    @Test
    public void test_CT_C1_LastIsR() {
        assertEquals(1, cw.count("car "));
    }

    /**
     * CT-C2 — last == 'r' = falso
     * Objetivo: validar caminho onde last ≠ 'r'.
     * Entrada: "cas "
     * Saída esperada: 1
     */
    @Test
    public void test_CT_C2_LastIsNotR() {
        assertEquals(1, cw.count("cas "));
    }

    /**
     * CT-D1 — last == 'r' (condição final) = verdadeiro
     * Objetivo: validar contagem correta quando string termina com 'r'.
     * Entrada: "car"
     * Saída esperada: 1
     */
    @Test
    public void test_CT_D1_FinalLastIsR() {
        assertEquals(1, cw.count("car"));
    }

    /**
     * CT-D2 — last == 'r' = falso
     * Objetivo: validar caminho final onde last ≠ 'r'.
     * Entrada: "cas"
     * Saída esperada: 1
     */
    @Test
    public void test_CT_D2_FinalLastIsNotR() {
        assertEquals(1, cw.count("cas"));
    }

    /**
     * CT-E1 — last == 's' (condição final) = verdadeiro
     * Objetivo: validar incremento final quando string termina com 's'.
     * Entrada: "as"
     * Saída esperada: 1
     */
    @Test
    public void test_CT_E1_FinalLastIsS() {
        assertEquals(1, cw.count("as"));
    }

    /**
     * CT-E2 — last == 's' = falso
     * Objetivo: validar caminho onde last não é 's'.
     * Entrada: "ar"
     * Saída esperada: 1
     */
    @Test
    public void test_CT_E2_FinalLastIsNotS() {
        assertEquals(1, cw.count("ar"));
    }
}
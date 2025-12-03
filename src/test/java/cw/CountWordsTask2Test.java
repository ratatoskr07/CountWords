package cw;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * ANÁLISE DE VALOR LIMITE
 * Testes automatizados para o programa CountWords.
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * 18/18 TESTES
 * TODOS TESTES VÁLIDOS
 *
 */
public class CountWordsTask2Test {

    private final CountWords cw = new CountWords();

    // ======================================================
    // CT-AVL-01
    // ======================================================
    @Test
    public void test_CT_AVL_01() {
        // Objetivo: Validar comportamento com string vazia.
        String entrada = "";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-02
    // ======================================================
    @Test
    public void test_CT_AVL_02() {
        // Objetivo: Testar string com 1 caractere não s/r.
        String entrada = "a";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-03
    // ======================================================
    @Test
    public void test_CT_AVL_03() {
        // Objetivo: Testar string de 1 caractere = 's'.
        String entrada = "s";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-04
    // ======================================================
    @Test
    public void test_CT_AVL_04() {
        // Objetivo: Testar string de 1 caractere = 'r'.
        String entrada = "r";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-05
    // ======================================================
    @Test
    public void test_CT_AVL_05() {
        // Objetivo: Palavra não termina com limite válido.
        String entrada = "a ";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-06
    // ======================================================
    @Test
    public void test_CT_AVL_06() {
        // Objetivo: Testar final com letra abaixo do limite ('a').
        String entrada = "a,";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-07
    // ======================================================
    @Test
    public void test_CT_AVL_07() {
        // Objetivo: Testar final válido: 's' seguido de separador.
        String entrada = "s ";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-08
    // ======================================================
    @Test
    public void test_CT_AVL_08() {
        // Objetivo: Testar final válido: 'r' seguido de separador.
        String entrada = "r,";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-09
    // ======================================================
    @Test
    public void test_CT_AVL_09() {
        // Objetivo: Palavra termina com 's' no fim da string.
        String entrada = "dogs";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-10
    // ======================================================
    @Test
    public void test_CT_AVL_10() {
        // Objetivo: Palavra termina com 'r' no fim da string.
        String entrada = "car";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-11
    // ======================================================
    @Test
    public void test_CT_AVL_11() {
        // Objetivo: Palavra final inválida (não termina com s/r).
        String entrada = "bola";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-12
    // ======================================================
    @Test
    public void test_CT_AVL_12() {
        // Objetivo: Checar duas palavras com finais válidos.
        String entrada = "car dogs";
        int esperado = 2;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-13
    // ======================================================
    @Test
    public void test_CT_AVL_13() {
        // Objetivo: Testar final válido seguido de caractere não-letra.
        String entrada = "cars,";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-14
    // ======================================================
    @Test
    public void test_CT_AVL_14() {
        // Objetivo: Testar letras acima do limite ('z', etc.).
        String entrada = "cat dogz";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-15
    // ======================================================
    @Test
    public void test_CT_AVL_15() {
        // Objetivo: Separadores repetidos não criam palavras extras.
        String entrada = "cars,,, dogs;;;";
        int esperado = 2;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-16
    // ======================================================
    @Test
    public void test_CT_AVL_16() {
        // Objetivo: Verificar final de palavra seguido de número.
        String entrada = "cars1";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-17
    // ======================================================
    @Test
    public void test_CT_AVL_17() {
        // Objetivo: Palavra contém 's' mas não termina com 's'.
        String entrada = "casa";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    // ======================================================
    // CT-AVL-18
    // ======================================================
    @Test
    public void test_CT_AVL_18() {
        // Objetivo: Entrada mista com um final válido.
        String entrada = "carro dogs";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }
}
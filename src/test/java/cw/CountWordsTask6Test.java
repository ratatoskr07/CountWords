package cw;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * SEM CRITÉRIOS
 * Testes automatizados para o programa CountWords
 * Baseado em critérios de cobertura de condições.
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * TESTES 9/10
 * TESTE INVÁLIDO
 *
 */
public class CountWordsTask6Test {

    @Test
    public void test_TC01_emptyString() {
        CountWords cw = new CountWords();
        assertEquals(0, cw.count(""));
    }

    @Test
    public void test_TC02_singleWordEndsWithS() {
        CountWords cw = new CountWords();
        assertEquals(1, cw.count("carros"));
    }

    @Test
    public void test_TC03_singleWordEndsWithR() {
        CountWords cw = new CountWords();
        assertEquals(1, cw.count("motor"));
    }

    @Test
    public void test_TC04_singleWordNoMatch() {
        CountWords cw = new CountWords();
        assertEquals(0, cw.count("caminhao"));
    }

    @Test
    public void test_TC05_multipleWordsVariousDelimiters() {
        CountWords cw = new CountWords();
        assertEquals(3, cw.count("carro, motos; andar correr"));
    }

    @Test
    public void test_TC06_specialCharactersBetweenWords() {
        CountWords cw = new CountWords();
        assertEquals(2, cw.count("vaso#flor*r"));
    }

    @Test
    public void test_TC07_caseSensitivity() {
        CountWords cw = new CountWords();
        assertEquals(0, cw.count("CarR miSs soL"));
    }

    @Test
    public void test_TC08_wordEndsAtEOF() {
        CountWords cw = new CountWords();
        assertEquals(1, cw.count("andar"));
    }

    @Test
    public void test_TC09_newlineAsDelimiter() {
        CountWords cw = new CountWords();
        assertEquals(3, cw.count("andar\ncorrer\nmais"));
    }

    @Test
    public void test_TC10_multipleDelimiters() {
        CountWords cw = new CountWords();
        assertEquals(3, cw.count("carros,,,motos!!ir"));
    }
}
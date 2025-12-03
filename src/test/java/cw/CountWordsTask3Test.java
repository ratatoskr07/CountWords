package cw;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;


/**
 * COBERTURA DE LINHAS
 * Testes automatizados para o programa CountWords.
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * 9/10 TESTES
 * 1 TESTE INVÁLIDO
 *
 */
public class CountWordsTask3Test {

    private CountWords cw;

    @Before
    public void setup() {
        cw = new CountWords();
    }

    // CW-LC-01
    @Test
    public void testEmptyString() {
        assertEquals(0, cw.count(""));
    }

    // CW-LC-02
    @Test
    public void testWordEndingWithSWithDelimiter() {
        assertEquals(1, cw.count("dogs "));
    }

    // CW-LC-03
    @Test
    public void testWordEndingWithRWithoutDelimiter() {
        assertEquals(1, cw.count("car"));
    }

    // CW-LC-04
    @Test
    public void testMultipleWordsEndingWithRandS() {
        assertEquals(4, cw.count("car dogs, tiger bus."));
    }

    // CW-LC-05
    @Test
    public void testWordsNotEndingWithRandS() {
        assertEquals(0, cw.count("hello world test"));
    }

    // CW-LC-06
    @Test
    public void testMultipleNonLetterDelimiters() {
        assertEquals(2, cw.count("cars!! bars??"));
    }

    // CW-LC-07
    @Test
    public void testLastCharNotRorS() {
        assertEquals(0, cw.count("test"));
    }

    // CW-LC-08
    @Test
    public void testUppercaseDoesNotCount() {
        assertEquals(0, cw.count("Car DogS buS"));
    }

    // CW-LC-09
    @Test
    public void testStartsWithNonLetter() {
        assertEquals(1, cw.count("  cars"));
    }

    // CW-LC-10
    @Test
    public void testSingleLongWordEndingInR() {
        assertEquals(1, cw.count("carfarbar"));
    }
}
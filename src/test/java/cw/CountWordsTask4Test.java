package cw;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

/**
 * COBERTURA DE RAMIFICAÇÕES
 * Testes automatizados para o programa CountWords.
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * 5/5 TESTES
 * VÁLIDOS
 *
 */

public class CountWordsTask4Test {

    private CountWords cw;

    @Before
    public void setUp() {
        cw = new CountWords();
    }

    /**
     * TC01
     * Objetivo: Exercitar o ramo verdadeiro do IF interno.
     * Entrada: "carlos "
     * Saída esperada: 1
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_TC01_TerminoComS_SeguidoPorSeparador() {
        String entrada = "carlos ";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    /**
     * TC02
     * Objetivo: Exercitar ramo falso do IF interno e do IF final.
     * Entrada: "casa"
     * Saída esperada: 0
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_TC02_PalavraSemS_ou_R() {
        String entrada = "casa";
        int esperado = 0;
        assertEquals(esperado, cw.count(entrada));
    }

    /**
     * TC03
     * Objetivo: Exercitar ramo verdadeiro do IF final.
     * Entrada: "motor"
     * Saída esperada: 1
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_TC03_PalavraTerminadaEmR_SemSeparador() {
        String entrada = "motor";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }

    /**
     * TC04
     * Objetivo: Exercitar múltiplos caminhos e ambos os ramos das decisões.
     * Entrada: "carro casas flor"
     * Saída esperada: 2
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_TC04_MultiplasPalavras_Mistos() {
        String entrada = "carro casas flor";
        int esperado = 2;
        assertEquals(esperado, cw.count(entrada));
    }

    /**
     * TC05
     * Objetivo: Ramo verdadeiro do IF interno, ramo falso do IF final.
     * Entrada: "computador "
     * Saída esperada: 1
     * Ambiente: Java 17 + JUnit 4.13.2
     */
    @Test
    public void test_TC05_RamoInternoTrue_FinalFalse() {
        String entrada = "computador ";
        int esperado = 1;
        assertEquals(esperado, cw.count(entrada));
    }
}
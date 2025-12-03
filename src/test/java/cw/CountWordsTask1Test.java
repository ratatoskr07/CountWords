package cw;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * PARTICIONAMENTO DE EQUIVALÊNCIA DE CLASSES
 * Script de Testes Automatizados para o programa CountWords
 * Framework: JUnit 4.13.2
 * Ambiente: Java 17
 *
 * 10/12 TESTES
 * 1 TESTE INVÁLIDO
 * 1 TESTE FALHO
 *
 */
public class CountWordsTask1Test {

    private final CountWords cw = new CountWords();

    /**
     * CT-01
     * Objetivo: Validar comportamento com string vazia.
     * Entrada: ""
     * Saída esperada: 0
     * Ambiente: Java 17, JUnit 4.13.2
     */
    @Test
    public void testCT01_StringVazia() {
        assertEquals(0, cw.count(""));
    }

    /**
     * CT-02
     * Objetivo: Garantir que palavras sem final 's' ou 'r' não sejam contadas.
     * Entrada: "casa bola teste"
     * Saída esperada: 0
     */
    @Test
    public void testCT02_SemPalavrasTerminadasEmSeOuR() {
        assertEquals(0, cw.count("casa bola teste"));
    }

    /**
     * CT-03
     * Objetivo: Contar palavras terminando em 's'.
     * Entrada: "cachorros gatos livros"
     * Saída esperada: 3
     */
    @Test
    public void testCT03_TerminaComS() {
        assertEquals(3, cw.count("cachorros gatos livros"));
    }

    /**
     * CT-04
     * Objetivo: Contar palavras terminando em 'r'.
     * Entrada: "andar correr dormir"
     * Saída esperada: 3
     */
    @Test
    public void testCT04_TerminaComR() {
        assertEquals(3, cw.count("andar correr dormir"));
    }

    /**
     * CT-05
     * Objetivo: Contar palavras que terminam em 's' e 'r'.
     * Entrada: "carros andar motos correr"
     * Saída esperada: 4
     */
    @Test
    public void testCT05_MisturaSTerminaR() {
        assertEquals(4, cw.count("carros andar motos correr"));
    }

    /**
     * CT-06
     * Objetivo: Validar separadores não-letras.
     * Entrada: "carros,,, motos!! andar??  correr"
     * Saída esperada: 4
     */
    @Test
    public void testCT06_SeparadoresNaoLetras() {
        assertEquals(4, cw.count("carros,,, motos!! andar??  correr"));
    }

    /**
     * CT-07
     * Objetivo: Sensibilidade a maiúsculas/minúsculas.
     * Entrada: "CarroS MotoR Andar"
     * Saída esperada: 0 (o programa só reconhece 's' e 'r' minúsculos)
     * TESTE COM FALHA
     */
    @Test
    public void testCT07_CaseSensitive() {
        assertEquals(1, cw.count("CarroS MotoR Andar"));
    }

    /**
     * CT-08
     * Objetivo: Palavra final terminando em 'r' ou 's' sem separador final.
     * Entrada: "andar"
     * Saída esperada: 1
     */
    @Test
    public void testCT08_PalavraFinalSemSeparador() {
        assertEquals(1, cw.count("andar"));
    }

    /**
     * CT-09
     * Objetivo: Strings complexas com vários separadores e palavras válidas.
     * Entrada: "carros e motos, andar; pular correr!"
     * Saída esperada: 5
     */
    @Test
    public void testCT09_MultiSeparadores() {
        assertEquals(5, cw.count("carros e motos, andar; pular correr!"));
    }

    /**
     * CT-10
     * Objetivo: Validar comportamento com null.
     * Entrada: null
     * Saída esperada: NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void testCT10_EntradaNula() {
        cw.count(null);
    }

    /**
     * CT-11
     * Objetivo: Entrada com números e símbolos no meio das palavras.
     * Entrada: "carro5s moto!r tes@te"
     * Saída esperada: 0
     * TESTE INVÁLIDO
     */
    @Test
    public void testCT11_PalavrasComSimbolosInternos() {
        assertEquals(0, cw.count("carro5s moto!r tes@te"));
    }

    /**
     * CT-12
     * Objetivo: Unicode e acentos.
     * Entrada: "corações flor rétror ápice"
     * Saída esperada: 3
     */
    @Test
    public void testCT12_UnicodeEAcentos() {
        assertEquals(3, cw.count("corações flor rétror ápice"));
    }
}
package br.edu.ufcg;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import br.edu.ufcg.BinarySearch;

public class BinarySearchTest {

    private BinarySearch implementation;

    @Before
    public void setUp(){
        this.implementation = new BinarySearch();
    }

    @Test
    public void testeTrue(){
        assert true;
    }

    @Test
    public void testeBasico1(){
        int[] array = new int[] {-1, 0, 3, 5, 9, 12};
        int x = 9;
        assertEquals(4, implementation.BinarySearch(array, x));
    }

    @Test
    public void testeBasico2(){
        int[] array = new int[] {-1, 0, 3, 5, 9, 12};
        int x = 2;
        assertEquals(-1, implementation.BinarySearch(array, x));
    }

    @Test
    public void testeArrayNumerosRepetidosElementoExistenoArray(){
        int[] array = new int[] {2, 2, 3, 3, 9, 12};
        int x = 3;
        assertEquals(2, implementation.BinarySearch(array, x));
    }

    @Test
    public void testeNumeroExisteNaUltimaPosicao(){
        int[] array = new int[] {-1, 0, 3, 5, 9, 12};
        int x = 12;
        assertEquals(5, implementation.BinarySearch(array, x));
    }

    @Test
    public void testeNumeroExisteNaPrimeiraPosicao(){
        int[] array = new int[] {3, 5, 9, 12};
        int x = 3;
        assertEquals(0, implementation.BinarySearch(array, x));
    }

    @Test
    public void testeNumeroExisteNoMeio(){
        int[] array = new int[] {2, 4, 6, 8, 10};
        int x = 6;
        assertEquals(2, implementation.BinarySearch(array, x));
    }



}

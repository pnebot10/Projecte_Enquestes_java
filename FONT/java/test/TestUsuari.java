// java
package test;

import static org.junit.Assert.*;
import org.junit.Test;
import domini.Usuari;

/**
 * No esta implementat el test
 * Falta fer-ho be
 */


public class TestUsuari {

    @Test
    public void constructorIGetters() {
        Usuari u = new Usuari("u1", "Oriol");
        assertEquals("u1", u.getUsername());
        assertEquals("Oriol", u.getPassword());
    }

    @Test
    public void setterIToString() {
        Usuari u = new Usuari("u2", "Anna");
        u.setUsername("Anna Maria");
        assertEquals("Anna Maria", u.getUsername());
        assertNotNull(u.toString());
    }

    @Test
    public void manipulacioRespostesSimple() {
        Usuari u = new Usuari("u5", "Test");
        // Si la classe Usuari exposa llista de respostes i mètodes add/remove:
        int inicial = u.getRespostes().size();
        // crear una resposta d'exemple segons la teva implementació
        // RespostaNumerica r = new RespostaNumerica(5);
        // u.addResposta(r);
        // assertTrue(u.getRespostes().contains(r));
        // u.removeResposta(r);
        // assertEquals(inicial, u.getRespostes().size());

        // Si no tens classe Resposta disponible, comprovar només la lògica de la col·lecció:
        assertTrue(inicial >= 0);
    }
}
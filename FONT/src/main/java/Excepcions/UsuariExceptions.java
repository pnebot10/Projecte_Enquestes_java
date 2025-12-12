package Excepcions;

/**
 * Excepció base per a tots els errors relacionats amb els usuaris.
 * <p>
 * Aquesta classe serveix com a superclasse per a les excepcions
 * específiques del domini d’usuaris.
 */
public class UsuariExceptions extends RuntimeException {

    /**
     * Crea una nova excepció d’usuari sense missatge associat.
     */
    public UsuariExceptions() {
        super();
    }

    /**
     * Crea una nova excepció d’usuari amb el missatge especificat.
     *
     * @param s missatge descriptiu de l’error
     */
    public UsuariExceptions(String s) {
        super(s);
    }
}


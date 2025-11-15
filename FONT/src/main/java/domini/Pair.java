package domini;

/**
 * Classe genèrica que representa un parell de valores relacionats.
 * @param <K> tipus del primer element (clau)
 * @param <V> tipus del segon element (valor)
 */
public class Pair<K, V> {
    /** Primer element del parell */
    private K first;
    /** Segon element del parell */
    private V second;

    /**
     * Crea un nou parell amb els valors donats.
     * @param first primer element.
     * @param second segon element.
     */
    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Retorna el primer element del parell de valors.
     * @return el primer element.
     */
    public K getFirst() {
        return first;
    }

    /**
     * Retorna el segon element del parell de valors.
     * @return el segundo elemento
     */
    public V getSecond() {
        return second;
    }

    /**
     * Cambia el primer elemento del par.
     * @param first nuevo valor para el primer elemento.
     */
    public void setFirst(K first) {
        this.first = first;
    }


    @Override
    /**
     * Retorna el contingut del parell en format string.
     * @return el parell en format string, de la forma (first,second).
     */
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    /**
     * Compara dos pairs segons els seus valors.
     * @param obj objecte amb el que comparar el pair.
     * @return boleà indicant si els dos pairs tenen el mateix valor.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Pair<?, ?> other = (Pair<?, ?>) obj;
        return (first == null ? other.first == null : first.equals(other.first))
                && (second == null ? other.second == null : second.equals(other.second));
    }

    /**
     * Calcula el hash del parell.
     * @return valor hash del parell.
     */
    @Override
    public int hashCode() {
        int result = (first != null ? first.hashCode() : 0);
        result = 31 * result + (second != null ? second.hashCode() : 0);
        return result;
    }
}

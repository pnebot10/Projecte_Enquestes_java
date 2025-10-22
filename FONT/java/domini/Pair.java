package domini;

/**
 * Clase genérica que representa un par (dos valores relacionados).
 * @param <K> tipo del primer elemento (clave)
 * @param <V> tipo del segundo elemento (valor)
 */
public class Pair<K, V> {

    private K first;
    private V second;

    /**
     * Crea un nuevo par con los valores dados.
     * @param first primer elemento
     * @param second segundo elemento
     */
    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Devuelve el primer elemento del par.
     * @return el primer elemento
     */
    public K getFirst() {
        return first;
    }

    /**
     * Devuelve el segundo elemento del par.
     * @return el segundo elemento
     */
    public V getSecond() {
        return second;
    }

    /**
     * Cambia el primer elemento del par.
     * @param first nuevo valor para el primer elemento
     */
    public void setFirst(K first) {
        this.first = first;
    }

    /**
     * Cambia el segundo elemento del par.
     * @param second nuevo valor para el segundo elemento
     */
    public void setSecond(V second) {
        this.second = second;
    }

    /**
     * Representación en texto del par.
     * @return cadena con el formato (first, second)
     */
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    /**
     * Compara dos pares según sus valores.
     * @param obj otro objeto a comparar
     * @return true si ambos pares tienen los mismos valores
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
     * Calcula el hash del par (útil para usarlo en colecciones como HashMap o HashSet)
     * @return valor hash del par
     */
    @Override
    public int hashCode() {
        int result = (first != null ? first.hashCode() : 0);
        result = 31 * result + (second != null ? second.hashCode() : 0);
        return result;
    }
}

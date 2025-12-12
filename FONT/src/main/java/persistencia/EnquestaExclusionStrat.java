package persistencia;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import dto.EnquestaDTO;

/**
 * Estrategia d'exclusió per a la serialització/deserialització de les enquestes.
 * Aquesta estratègia exclou el camp "preguntes" de l'objecte EnquestaDTO durant
 * la persistència per a evitar carregar dades innecessàries.
 */
public class EnquestaExclusionStrat implements ExclusionStrategy {


    /**
     * Constructor per defecte de l'estratègia d'exclusió.
     */
    public EnquestaExclusionStrat() {}

    /** Mètode que determina si un camp ha de ser exclòs durant la serialització/deserialització.
     * @param f Atributs del camp a avaluar.
     * @return true si el camp ha de ser exclòs, false en cas contrari.
     */
    public boolean shouldSkipField(FieldAttributes f) {
        //A persistencia hi ha alguna crida que no necessita les preguntes de l'enquesta
        if (f.getName().equals("preguntes")) {
            return f.getDeclaringClass().equals(EnquestaDTO.class);
        }
        return false;
    }

    /** Mètode que determina si una classe ha de ser exclosa durant la serialització/deserialització.
     * @param clazz Classe a avaluar.
     * @return false ja que no s'exclouen classes completes en aquesta estratègia.
     */
    public boolean shouldSkipClass(Class<?> clazz) {
        return false;
    }
}

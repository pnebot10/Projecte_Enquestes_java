package persistencia;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import dto.EnquestaDTO;

public class EnquestaExclusionStrat implements ExclusionStrategy {

    public boolean shouldSkipField(FieldAttributes f) {
        //A persistencia hi ha alguna crida que no necessita les preguntes de l'enquesta
        if (f.getName().equals("preguntes")) {
            return f.getDeclaringClass().equals(EnquestaDTO.class);
        }
        return false;
    }

    public boolean shouldSkipClass(Class<?> clazz) {
        return false;
    }
}

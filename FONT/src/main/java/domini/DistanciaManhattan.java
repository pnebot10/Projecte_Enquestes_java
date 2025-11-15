package domini;

import java.util.ArrayList;


/**
 * Implementació de l'estratègia de càlcul de distància de Manhattan entre dos perfils de respostes.
 * Aquesta classe calcula la distància de Manhattan entre les respostes de dos usuaris,
 * utilitzant sumes absolutes d'atributs i tractant casos especials de respostes buides.
 * S'utilitza en la comparació de perfils dins l'anàlisi de clusters.
 */
public class DistanciaManhattan implements Distancia {

    /**
     * Creadora per defecte de la classe DistanciaManhattan.
     */
    public DistanciaManhattan() {}

    /**
     * Calcula la distancia de Manhattan entre dues persones.
     * @param Persona1 Llistat de respostes de la primera persona.
     * @param Persona2 Llistat de respostes de la segona persona.
     * @return Distancia de Manhattan entre les dues persones si tenen el mateix nombre de respostes, 1 en cas contrari. Seguint les següents excepcions:
     * Assumim que si cap de les dues persones ha respost una pregunta, la distancia local per aquella pregunta serà 0.
     * També assumim que si una de les dues persones no ha respost una pregunta, la distancia local es 1
     */
    public double calcularDistancia(ArrayList<Resposta<?>> Persona1, ArrayList<Resposta<?>> Persona2) {
        //Alguna cosa ha surtit malament. Les dues persones han de tenir el mateix nombre de respostes.
        if (Persona1.size() != Persona2.size()) return 1;
        if (Persona1.isEmpty()) return 0;

        //El tamany de les dues llistes sempre sera igual
        int size = Persona1.size();
        double distancia = 0;

        //Recorrem totes les respostes a les preguntes
        //Cost O(n*l^2) on n es el nombre de preguntes i l la longitud maxima d'una resposta de text
        for (int i = 0; i < size; i++) {
            if (Persona1.get(i) == null && Persona2.get(i) == null)  distancia += 0;
            else if (Persona1.get(i) == null || Persona2.get(i) == null) distancia += 1.0/(size);
            else {
                //Cost O(l1*l2) -> O(l^2)
                distancia += Persona1.get(i).getPregunta().distance(Persona1.get(i), Persona2.get(i))/size;
            }
        }

        //Cost (O(n*l^2))
        //Suma de les distancies locals dividit pel nombre de preguntes
        return distancia;
    }
}

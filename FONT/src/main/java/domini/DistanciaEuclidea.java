package domini;

import java.util.ArrayList;
/**
 * Implementació de l'estratègia de càlcul de distància Euclídea entre dues persones.
 * Aquesta classe calcula la distància Euclídea entre dos perfils de respostes,
 * tenint en compte casos especials com preguntes no contestades per cap o només un dels usuaris.
 * S'utilitza en la comparació de perfils per a l'anàlisi de clústers.
 */
public class DistanciaEuclidea implements Distancia {

    /**
     * Creadora per defecte de la classe DistanciaEuclidea.
     */
    public DistanciaEuclidea() {}


    /**
     * Calcula la distancia Euclidea entre dues persones
     * @param Persona1 Llistat de respostes de la primera persona
     * @param Persona2 Llistat de respostes de la segona persona
     * @return Distancia Euclidea entre les dues persones
     * Assumim que si cap de les dues persones ha respost una pregunta, aquesta no es tindra en compte
     * També assumim que si una de les dues persones no ha respost una pregunta, la distancia local es 1
     */
    public double calcularDistancia(ArrayList<Resposta<?>> Persona1, ArrayList<Resposta<?>> Persona2) {
        //Alguna cosa ha surtit malament. Les dues persones han de tenir el mateix nombre de respostes.
        if (Persona1.size() != Persona2.size()) return 1;
        if (Persona1.isEmpty()) return 0;

        //El tamany de les dues llistes sempre sera igual
        int size = Persona1.size();
        double distancia = 0;

        //Recorrem totes les respostes a les preguntes.
        //Cost O(n*l^2) on n es el nombre de preguntes i l la mida maxima d'una resposta
        for (int i = 0; i < size; i++) {
            if (Persona1.get(i) == null && Persona2.get(i) == null)  distancia += 0;
            else if (Persona1.get(i) == null || Persona2.get(i) == null) distancia += 1;
            else {
                //Cost O(l^2) on l es la mida maxima d'una resposta
                double dLocal = Persona1.get(i).getPregunta().distance(Persona1.get(i), Persona2.get(i));
                distancia += (dLocal * dLocal);
            }
        }

        //Cost O(n*l^2)
        //Suma de les distancies locals dividit pel nombre de preguntes
        return Math.sqrt(distancia)/size;
    }
}

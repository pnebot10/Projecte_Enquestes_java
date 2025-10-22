package domini;

import java.util.ArrayList;

public class DistanciaEuclidea implements Distancia {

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
        double distancia = 0;

        //El tamany de les dues llistes sempre sera igual
        int size = Persona1.size();
        int N = size;

        //En cas que hi hagi preguntes on tots dos usuaris no hagin respost, aquestes no es tindran en compte
        for (int i = 0; i < size; i++)
            if (Persona1.get(i) == null && Persona2.get(i) == null)
                --N;



        //Recorrem totes les respostes a les preguntes
        for (int i = 0; i < size; i++) {
            // Considerem nomes les preguntes on algu ha respost
            if (Persona1.get(i) != null || Persona2.get(i) != null) {
                if (Persona1.get(i) == null || Persona2.get(i) == null) {
                    // Distancia maxima per a quan un respon i l'altre no
                    distancia += 1;
                } else {
                    // Utilitzem la implementacio local de la pregunta
                    double dLocal = Persona1.get(i).getPregunta().distance(Persona1.get(i), Persona2.get(i));
                    distancia += (dLocal * dLocal);
                }
            }
        }

        //En el cas de no tenir cap pregunta en comú diem que les respostes son totalment diferents
        if (N == 0) return 1;

        //Suma de les distancies locals dividit pel nombre de preguntes
        return Math.sqrt(distancia)/N;
    }
}

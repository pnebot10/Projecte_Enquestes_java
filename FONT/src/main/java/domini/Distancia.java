package domini;

import java.util.ArrayList;
/**
 * Interfície que defineix el contracte per calcular la distància entre dues persones
 * en funció de les seves respostes.
 * Permet implementar diferents estratègies de càlcul de distància (Euclídea, Manhattan, etc.),
 * proporcionant un mètode comú que compara dos perfils de respostes.
 */
public interface Distancia {
/**
 * Calcula la distància entre dos usuaris, representats per les seves llistes de respostes.
 *
 * @param Persona1 Llista de respostes del primer usuari.
 * @param Persona2 Llista de respostes del segon usuari.
 * @return Valor decimal que representa la distància entre els dos perfils.
 * */
    double calcularDistancia(ArrayList<Resposta<?>> Persona1, ArrayList<Resposta<?>> Persona2);
}

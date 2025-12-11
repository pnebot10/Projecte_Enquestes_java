package domini;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import Excepcions.*;
/**
 * Representa una pregunta de tipus noOrdenada dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link PreguntaNoOrdenada} i implementa
 * el comportament específic per a preguntes on la resposta és una de les
 * multiples opcions que pot escollir l'usuari.</p>
 */
public class PreguntaNoOrdenadaUnica extends PreguntaNoOrdenada {
    /**Llista de respostes associades a aquesta pregunta.*/
    private ArrayList<RespostaNoOrdenadaUnica> respostesUnica;

    /**
     * Constructor per defecte.
     */
    public PreguntaNoOrdenadaUnica () {
        super();
        this.respostesUnica = new ArrayList<>();
    }

    /**
     * Constructor amb paràmetres.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.
     * @param op Les opcions disponibles per a la pregunta.
     */
    public PreguntaNoOrdenadaUnica(String pregunta, boolean obligatori, ArrayList<String> op) {
        super(pregunta, obligatori, op);
        this.respostesUnica = new ArrayList<>();
    }

    /**
     * Constructor amb paràmetres.
     * @param id Identificador de la pregunta.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.
     * @param op Les opcions disponibles per a la pregunta.
     */
    public PreguntaNoOrdenadaUnica(int id, String pregunta, boolean obligatori, ArrayList<String> op) {
        super(id,pregunta, obligatori, op);
        this.respostesUnica = new ArrayList<>();
    }

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public void esborrarPregunta() {
        for (RespostaNoOrdenadaUnica r : respostesUnica) {
            r.esborrarResposta();
        }
        respostesUnica.clear();
    }
    /**
     * Retorna la informació de la pregunta en format exportable.
     * @return Cadena de text que conté el tipus de pregunta, el text, si és obligatòria,
     * el nombre d’opcions i cadascuna de les opcions disponibles, separats pel delimitador "/_/".
     */
    public String getInfoExportar(){
        //pregunta/_/obligatoria/_/numop/_/op1/_/...
        StringBuilder info = new StringBuilder();
        String aux = "/_/";
        info.append(aux).append("PreguntaNoOrdenadaUnica").append(aux).append(getQuestion()).append(aux);
        String ob = String.valueOf(getQuestion());
        info.append(ob).append(aux);

        ArrayList<String> opcions = getOpcions();
        info.append(String.valueOf(opcions.size()));
        for(String s : opcions) info.append(aux).append(s);

        return info.toString();
    }

    /**
     * Calcula la distància entre dues respostes de tipus RespostaNoOrdenadaUnica.
     * @param rUser1 La primera resposta de l'usuari de tipus RespostaNoOrdenadaUnica.
     * @param rUser2 La segona resposta de l'usuari de tipus RespostaNoOrdenadaUnica.
     * @return 0 si les respostes són iguals, 1 en cas contrari.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        if (rUser1 == null && rUser2 == null) return 0.0;
        else if (rUser1 == null || rUser2 == null) return 1.0;
        RespostaNoOrdenadaUnica r1 = (RespostaNoOrdenadaUnica) rUser1;
        RespostaNoOrdenadaUnica r2 = (RespostaNoOrdenadaUnica) rUser2;
        if (r1.getAnswer() == null && r2.getAnswer() == null) return 0.0;
        else if (r1.getAnswer() == null || r2.getAnswer() == null) return 1.0;
        //Cost O(t) al comprarar nomes strings
        if (r1.getAnswer().equals(r2.getAnswer())) return 0;
        //Cost total O(t)
        return 1;
    }

    /**
     * Calcula el centroid de les respostes proporcionades.
     * @param respostes Llista de respostes de tipus RespostaNoOrdenadaUnica.
     * @return El centroid com una resposta de tipus RespostaNoOrdenadaUnica.
     * Retorna la resposta que més es repeteix (moda).
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        //Guardem comptadors per saber la moda
        Map<String, Integer> res = new HashMap<>();
        RespostaNoOrdenadaUnica res1 = new RespostaNoOrdenadaUnica(null, this, null);
        if (respostes == null || respostes.isEmpty()) return res1;
        //Per cada resposta agafem el numero anterior i li sumem 1 (calcul moda)
        //Cost O(m) on m es el numero de usuaris -> num. max de respostes
        for (Resposta<?> resposta : respostes) {
            RespostaNoOrdenadaUnica r1 = (RespostaNoOrdenadaUnica) resposta;
            if (r1 != null && r1.getAnswer() != null && !r1.getAnswer().isEmpty()) res.put(r1.getAnswer(), res.getOrDefault(r1.getAnswer(), 0) + 1);
        }

        //Recorrem les respostes per a saber quin es el que mes es repeteix
        if (respostes.isEmpty()) return res1;
        //Treiem el
        int max = 0;
        String valMax = null;

        //Cost O(k) on k es el numero d'opcions diferents.
        for (Map.Entry<String, Integer> r : res.entrySet()) {
            if (max < r.getValue()) {
                max = r.getValue();
                valMax = r.getKey();
            }
        }
        res1.setAnswer(valMax);
        //Cost O(m + k)
        return res1;
    }

    /**
     * Crea una nova resposta per a aquesta pregunta de tipus múltiple no ordenada unica.
     * @param resp objecte que conté la resposta que es vol crear.
     * @param u Usuari que ha respost la pregunta.
     * @return La resposta creada i associada a aquesta pregunta.
     */
    public Resposta<?> crearResposta(Object resp,Usuari u) {
        //Format per respondre una pregunta no ordenada unica: "1"(El numero de la opcio escollida)



        RespostaNoOrdenadaUnica resNOU = new RespostaNoOrdenadaUnica(String.valueOf(resp), this, u);
        respostesUnica.add(resNOU);
        return resNOU;
    }

    /**
     * Verifica si una resposta és vàlida segons les regles de la pregunta.
     * @param resp l'objecte resposta que es vol validar.
     * @return {@code true} si la resposta és vàlida.
     * @throws FormatRespostaIncorrecte si la resposta no compleix els requisits específics de format.
     */
    public boolean isRespostaValida(Object resp)throws FormatRespostaIncorrecte, NumberFormatException {
        ArrayList<String> opcions = getOpcions();

        if(!opcions.contains(String.valueOf(resp))) {
            throw new FormatRespostaIncorrecte("La opcio resposta :"+resp+" no es valida per a la pregunta : "+getQuestion()+
                    "\nLes opcions son: "+getOpcions());
        }
        return true;
    }

    @Override
    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaNoOrdenadaUnica.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaNoOrdenadaUnica) respostesUnica.add((RespostaNoOrdenadaUnica) r);
    }

    @Override
    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     * @return Una llista amb totes les respostes de tipus RespostaNoOrdenadaUnica.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<>(respostesUnica);
    }

    @Override
    /**
     * Desassocia una resposta d'aquesta pregunta.
     * @param r Resposta que es vol desassociar de la pregunta.
     */
    public void desassociarResposta(Resposta<?> r) {
        if (r instanceof RespostaNoOrdenadaUnica) respostesUnica.remove((RespostaNoOrdenadaUnica) r);
    }

    /**
     * Permet obtenir la informació de la pregunta en format string.
     * @param mostrarResposta boolea q ens indica si volem imprimir les respostes
     * @param username string que ens indica l'username de l'usuari del que volem imprimir la resposta
     * @return la informació de la pregunta en format String.
     */
    public String preguntaToString(boolean mostrarResposta, String username) {
        String res = "idPregunta = " + getIdPregunta() + " pregunta: " + getQuestion() + " obligatoria: " + getObligatori() + " opcions: ";
        for(String op: getOpcions()){
            res += op + " ";
        }
        if(mostrarResposta){
            for (Resposta r : respostesUnica) {
                if (r.getUsuari().getUsername().equals(username)) {
                    res += "la resposta es ";
                    res += r.answerToString();
                }
            }
        }
        return res;
    }


}
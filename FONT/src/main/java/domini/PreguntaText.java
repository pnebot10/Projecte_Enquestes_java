package domini;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
/**
 * Representa una pregunta de tipus text dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link Pregunta} i implementa
 * el comportament específic per a preguntes on la resposta és una cadena
 * de text lliure introduïda per l’usuari.</p>
 */
public class PreguntaText extends Pregunta {
    /**Llista de respostes de tipus text associades a aquesta pregunta.*/
    private ArrayList<RespostaText> respostesText;

    /**
     * Constructor per defecte.
     */
    public PreguntaText() {
        super();
        this.respostesText = new ArrayList<>();
    }

    /** Constructor de la classe PreguntaText.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.
     */
    public PreguntaText(String pregunta, boolean obligatori) {
        super(pregunta, obligatori); //constructor classe Pregunta
        this.respostesText = new ArrayList<>();
    }

    /** Constructor de la classe PreguntaText.
     * @param id Identificador únic de la pregunta dintre de l'enquesta.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.
     */
    public PreguntaText(int id,String pregunta, boolean obligatori) {
        super(id,pregunta, obligatori); //constructor classe Pregunta
        this.respostesText = new ArrayList<>();
    }

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public void esborrarPregunta() {
        for (RespostaText r : respostesText) {
            r.esborrarResposta();
        }
        respostesText.clear();
    }

    /**
     * Calcula la distància entre dues respostes de text utilitzant l'algorisme de Levenshtein.
     * @param rUser1 La primera resposta de text.
     * @param rUser2 La segona resposta de text.
     * @return La distància normalitzada entre les dues respostes.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        if (rUser1 == null && rUser2 == null) return 0;
        else if (rUser1 == null || rUser2 == null) return 1;

        RespostaText r1 = (RespostaText) rUser1;
        RespostaText r2 = (RespostaText) rUser2;
        if (r1.getAnswer() == null && r2.getAnswer() == null) return 0;
        else if (r1.getAnswer() == null || r2.getAnswer() == null) return 1;

        int length1 = r1.getAnswer().length();
        int length2 = r2.getAnswer().length();
        if (length1 == 0 && length2 == 0) return 0;
        else if (length1 == 0 || length2 == 0) return 1;

        ArrayList<ArrayList<Integer>> helper = new ArrayList<>();
        //Inicialitza una matriu auxiliar per a l'algorisme de Lev, i aixi evitar recalculs
        //Cost O(l1*l2)
        for (int i = 0; i <= length1; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j <= length2; j++) {
                row.add(-1);
            }
            helper.add(row);
        }

        //Calcula la distancia de Levenshtein
        //Cost O(l1*l2)
        double dLocal = lev(r1.getAnswer(), r2.getAnswer(), length1, length2, helper) - Math.abs(length1 - length2);
        dLocal = dLocal/(Math.max(length1,length2)-Math.abs(length1-length2));

        //Cost total O(l1*l2)
        return dLocal;
    }

    /** Calcula la distancia de Levenshtein entre dues cadenes de text.
     * @param S1 La primera cadena de text.
     * @param S2 La segona cadena de text.
     * @param l1 La longitud de la primera cadena.
     * @param l2 La longitud de la segona cadena.
     * @return La distancia de Levenshtein entre les dues cadenes.
     * */
    private int lev(String S1, String S2, int l1, int l2, ArrayList<ArrayList<Integer>> helper) {

        if (helper.get(l1).get(l2) != -1) return helper.get(l1).get(l2);

        if (Math.min(l1, l2) == 0) {
            helper.get(l1).set(l2, Math.max(l1, l2));
            return helper.get(l1).get(l2);
        }
        int lev1 = lev(S1, S2,l1 - 1, l2, helper) + 1;
        int lev2 = lev(S1, S2, l1, l2 - 1, helper) + 1;
        int lev3 = lev(S1, S2, l1 - 1, l2 - 1,helper);

        if (S1.charAt(l1 - 1) != S2.charAt(l2 - 1)) lev3++;

        helper.get(l1).set(l2, Math.min(lev1, Math.min(lev2, lev3)));
        //Cost total O(l1*l2)
        return helper.get(l1).get(l2);
    }


    /**
     * Calcula el centroid de les respostes de text.
     * El centroid és la paraula o paraules més freqüents entre totes les respostes.
     * @param respostes Llista de respostes de text
     * @return RespostaText amb les paraules més freqüents separades per espais com si fos un text normal.
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        RespostaText res = new RespostaText(null, this, null);
        if (respostes == null || respostes.isEmpty()) return res;
        //Per cada resposta comptem la frequencia de cada paraula
        //Cost O(m*p) on m es el nombre de respostes i p el numero de paraules diferents
        for (Resposta<?> r : respostes) {
            if (r == null) continue;
            String answer = ((RespostaText) r).getAnswer();
            if (answer != null) {
                //Aixo permet separar una entrada en un vector de paraules segons els espais
                String[] paraules = answer.split("\\s+");
                for (String p : paraules) {
                    if (!p.isEmpty()) {
                        freq.put(p, freq.getOrDefault(p, 0) + 1);
                    }
                }
            }
        }

        // Busquem quina es la frequencia maxima
        //Cost O(p) on p es el numero de paraules diferents
        int maxFreq = 0;
        for (int f : freq.values()) {
            if (f > maxFreq) maxFreq = f;
        }

        // Posem totes les paraules que tenen la frequencia maxima en un array
        //Cost O(p) on p es el numero de paraules diferents
        ArrayList<String> centroidWords = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == maxFreq) {
                centroidWords.add(entry.getKey());
            }
        }
        if (centroidWords.isEmpty()) return res;

        // Unir les paraules en un sol string
        String centroidText = String.join(" ", centroidWords);


        //Cost total O(m*p)
        res.setAnswer(centroidText);
        return res;
    }

    /**
     * Crea una nova resposta per a aquesta pregunta de tipus text.
     * @param resp objecte que conté la resposta que es vol crear.
     * @param u Usuari que ha respost la pregunta.
     * @return La resposta creada i associada a aquesta pregunta.
     */
    public Resposta<?> crearResposta(Object resp,Usuari u) {
        String respostaText = String.valueOf(resp);
        RespostaText rt = new RespostaText(respostaText, this, u);
        respostesText.add(rt);
        return rt;
    }


    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaText.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaText) respostesText.add((RespostaText) r);
    }


    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     * @return Una llista amb totes les respostes de tipus RespostaText.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<Resposta<?>>(respostesText);
    }

    /**
     * Desassocia una resposta d'aquesta pregunta.
     * @param r Resposta que es vol desassociar de la pregunta.
     */
    public void desassociarResposta(Resposta<?> r) {
        if (r instanceof RespostaText) respostesText.remove((RespostaText) r);
    }

    /**
     * Retorna la informació de la pregunta en format exportable.
     * @return Cadena de text que conté el tipus de pregunta, el text i si és obligatòria,
     * separats pel delimitador "/_/".
     */
    public String getInfoExportar(){
        //pregunta/_/obligatoria/_/numop/_/op1/_/...
        StringBuilder info = new StringBuilder();
        String aux = "/_/";
        String ob = String.valueOf(getObligatori());
        info.append(aux).append("PreguntaText").append(aux).append(getQuestion()).append(aux).append(ob);
        return info.toString();
    }

    /**
     * Permet obtenir la informació de la pregunta en format string.
     * @param mostrarResposta boolea q ens indica si volem imprimir les respostes
     * @param username string que ens indica l'username de l'usuari del que volem imprimir la resposta
     * @return la informació de la pregunta en format String.
     */
    public String preguntaToString(boolean mostrarResposta, String username){
        String res = "idPregunta = " + getIdPregunta() + " pregunta: " + getQuestion() + " obligatoria: " + getObligatori();
        if(mostrarResposta){
            for (Resposta r : respostesText) {
                if (r.getUsuari().getUsername().equals(username)) {
                    res += " la resposta es ";
                    res += r.answerToString();
                }
            }
        }
        return res;
    }

}

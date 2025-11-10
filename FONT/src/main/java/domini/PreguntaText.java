package domini;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/**
 * Representa una pregunta de tipus text dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link Pregunta} i implementa
 * el comportament específic per a preguntes on la resposta és una cadena
 * de text lliure introduïda per l’usuari.</p>
 */
public class PreguntaText extends Pregunta {

    private ArrayList<RespostaText> respostesText;

    /**
     * Constructor per defecte.
     */
    public PreguntaText() {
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

        double dLocal = lev(r1.getAnswer(), r2.getAnswer()/*, length1, length2*/) - Math.abs(length1 - length2);
        dLocal = dLocal/(Math.max(length1,length2)-Math.abs(length1-length2));

        return dLocal;
    }

    /** Calcula la distancia de Levenshtein entre dues cadenes de text.
     * @param s1 La primera cadena de text.
     * @param s2 La segona cadena de text.
     * @return La distancia de Levenshtein entre les dues cadenes.
     * */
    private int lev(String s1, String s2) {
        int l1 = s1.length();
        int l2 = s2.length();

        // La matriu 'dp' guarda els resultats intermedis
        int[][] dp = new int[l1 + 1][l2 + 1];

        // 1. Inicialitzem la primera fila i columna
        // Cost de convertir un string buit a s2[0..j] (j insercions)
        for (int j = 0; j <= l2; j++) {
            dp[0][j] = j;
        }
        // Cost de convertir s1[0..i] a un string buit (i eliminacions)
        for (int i = 0; i <= l1; i++) {
            dp[i][0] = i;
        }

        // 2. Omplim la resta de la matriu
        for (int i = 1; i <= l1; i++) {
            for (int j = 1; j <= l2; j++) {

                // Si els caràcters són iguals, el cost de substitució és 0
                // Si no, és 1
                int cost = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 0 : 1;

                // El cost d'aquesta cel·la és el mínim de les 3 operacions:
                int eliminacio = dp[i - 1][j] + 1;       // Venir de dalt
                int insercio = dp[i][j - 1] + 1;         // Venir de l'esquerra
                int substitucio = dp[i - 1][j - 1] + cost; // Venir de la diagonal

                dp[i][j] = Math.min(eliminacio, Math.min(insercio, substitucio));
            }
        }

        // El resultat final és a la cantonada inferior dreta
        return dp[l1][l2];
    }

    /**
     * Calcula el centroid de les respostes de text.
     * El centroid és la paraula o paraules més freqüents entre totes les respostes.
     * @param respostes Llista de respostes de text
     * @return RespostaText amb les paraules més freqüents separades per espais com si fos un text normal.
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        Map<String, Integer> freq = new HashMap<>();

        for (Resposta<?> r : respostes) {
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

        // Buscar la frecuencia máxima
        int maxFreq = 0;
        for (int f : freq.values()) {
            if (f > maxFreq) maxFreq = f;
        }
        // Recoger todas las palabras con frecuencia máxima
        ArrayList<String> centroidWords = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == maxFreq) {
                centroidWords.add(entry.getKey());
            }
        }
        // Unir les paraules en un sol string
        String centroidText = String.join(" ", centroidWords);
        RespostaText r = new RespostaText();
        r.setAnswer(centroidText);

        return r;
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

    @Override
    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaText.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaText) respostesText.add((RespostaText) r);
    }

    @Override
    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     * @return Una llista amb totes les respostes de tipus RespostaText.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<Resposta<?>>(respostesText);
    }

    @Override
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

}

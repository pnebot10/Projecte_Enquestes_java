package domini;

import java.util.*;
import Excepcions.*;
/**
 * Representa una pregunta de tipus noOrdenada dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link PreguntaNoOrdenada} i implementa
 * el comportament específic per a preguntes on la resposta és una o diverses de les
 * multiples opcions que pot escollir l'usuari.</p>
 */
public class PreguntaNoOrdenadaMultiple extends PreguntaNoOrdenada {
    /**Llista de respostes associades a aquesta pregunta.*/
    private ArrayList<RespostaNoOrdenadaMultiple> respostes;
    /**
     * Constructor per defecte.
     */
    public PreguntaNoOrdenadaMultiple () {
        super();
        this.respostes = new ArrayList<>();
    }

    /**
     * Constructor amb paràmetres.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.

     * @param op Les opcions disponibles per a la pregunta.
     */
    public PreguntaNoOrdenadaMultiple(String pregunta, boolean obligatori, ArrayList<String> op) {
        super(pregunta, obligatori, op);
        this.respostes = new ArrayList<>();
    }

    /**
     * Constructor amb paràmetres.
     * @param id Identificador únic de la pregunta dins l'enquesta.
     * @param pregunta El text de la pregunta.
     * @param obligatori Indica si la pregunta és obligatòria.
     * @param op Les opcions disponibles per a la pregunta.
     */
    public PreguntaNoOrdenadaMultiple(int id, String pregunta, boolean obligatori, ArrayList<String> op) {
        super(id, pregunta, obligatori, op);
        this.respostes = new ArrayList<>();
    }

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public void esborrarPregunta() {
        for (RespostaNoOrdenadaMultiple r : respostes) {
            r.esborrarResposta();
        }
        respostes.clear();
    }

    /**
     * Calcula la distància entre dues respostes utilitzant la distància de Jaccard.
     * @param rUser1 La primera resposta de l'usuari de tipus RespostaNoOrdenadaMultiple.
     * @param rUser2 La segona resposta de l'usuari de tipus RespostaNoOrdenadaMultiple.
     * @return La distància entre les dues respostes seguint la distància de Jaccard.
     * Si les dues respostes són nulls, retorna 0.0. Si una de les respostes és null, retorna 1.0.
     * Si ambdós conjunts estan buits, retorna 0.0, en cas contrari calcula la distància de Jaccard.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        //Si els dos son nulls la distancia es 0, si un es null la distancia es 1
        if (rUser1 == null && rUser2 == null) return 0.0;
        else if (rUser1 == null || rUser2 == null) return 1.0;
        //Sabem que les dues respostes pertanyen a aquesta pregunta i per tant son del tipus correcte
        RespostaNoOrdenadaMultiple r1 = (RespostaNoOrdenadaMultiple) rUser1;
        RespostaNoOrdenadaMultiple r2 = (RespostaNoOrdenadaMultiple) rUser2;

        if (r1.getAnswer() == null && r2.getAnswer() == null) return 0.0;
        else if (r1.getAnswer() == null || r2.getAnswer() == null) return 1.0;

        int sizeS1 = r1.getAnswer().size();
        int sizeS2 = r2.getAnswer().size();

        //Si ambdós conjunts estan buits, la distància és 0 i aixi evitem també divisió per zero
        if (sizeS1 == 0 && sizeS2 == 0) return 0.0;

        // Convertir a sets de strings
        //Cost O(k) sent k el nombre maxim d'opcions seleccionades en una resposta
        Set<String> interseccio = new LinkedHashSet<>(r1.getAnswer());
        //Calcula la intersecció d'ambdos conjunts
        //Cost O(k)
        interseccio.retainAll(r2.getAnswer());

        // El tamany de la unio es calcula sumant els tamanys dels dos conjunts i restant la intersecció
        double jaccard = (double) interseccio.size() / (double) (sizeS1 + sizeS2 - interseccio.size());
        //Cost O(k)
        return 1.0 - jaccard;
    }

    /**
     * Calcula el centroid de les respostes utilitzant la moda.
     * @param respostes Llista de respostes de tipus RespostaNoOrdenadaMultiple.
     * @return El centroid calculat com una resposta que conté les opcions més freqüents.
     * Si hi ha múltiples opcions amb la mateixa freqüència màxima, totes es retornen.
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        RespostaNoOrdenadaMultiple r = new RespostaNoOrdenadaMultiple(null, this, null);
        if (respostes == null || respostes.isEmpty()) return r;
        Map<String, Integer> res = new HashMap<>();

        //Per cada resposta agafem el numero anterior i li sumem 1 (calcul moda)
        //Cost O(m*k) on m es el nombre de respostes i k el nombre maxim d'opcions seleccionades en una resposta
        for (Resposta<?> resposta : respostes) {
            RespostaNoOrdenadaMultiple r1 = (RespostaNoOrdenadaMultiple) resposta;
            if (r1 == null) continue;
            if (r1.getAnswer() == null) continue;
            for (String s : r1.getAnswer()) {
                res.put(s, res.getOrDefault(s, 0) + 1);
            }
        }

        Integer max = 0;
        Set<String> cjtRespostesComunes = new LinkedHashSet<>();

        //Agafa el valor maxim
        //Cost O(k)
        for (Integer value : res.values()) if (value > max) max = value;

        //Agafa totes les claus que tenen el valor maxim
        //Cost O(k)
        for (Map.Entry<String, Integer> entry : res.entrySet()) {
            if (entry.getValue().equals(max)) {
                cjtRespostesComunes.add(entry.getKey());
            }
        }
        if (cjtRespostesComunes.isEmpty()) return r;
        r.setAnswer(cjtRespostesComunes);
        //Cost total O(m*k)
        return r;
    }

    @Override
    /**
     * Crea una nova resposta per a aquesta pregunta de tipus múltiple no ordenada multiple.
     * @param resp objecte que conté la resposta que es vol crear.
     * @param u Usuari que ha respost la pregunta.
     * @return La resposta creada i associada a aquesta pregunta.
     * @throws IllegalArgumentException Si el tipus de l'objecte {@code resp} no és vàlid.
     */
    public Resposta<?> crearResposta(Object resp, Usuari u) throws IllegalArgumentException {
        //Format per respondre una pregunta no ordenada multiple: [1, 2, ...](posar nombre opcions en ordre creixent)
        if (!(resp instanceof  String)) throw new IllegalArgumentException("Format invalid a " + this.getClass().getName() + ", s'esperava String.");
        String contingut = ((String) resp);
        String[] parts = contingut.split("&");


        Set<String> respostesUsuari = new LinkedHashSet<>(Arrays.asList(parts));

        RespostaNoOrdenadaMultiple respostaNOM = new RespostaNoOrdenadaMultiple(respostesUsuari, this, u);
        respostes.add(respostaNOM);
        return respostaNOM;
    }


    /**
     * Verifica si una resposta és vàlida segons les regles de la pregunta.
     * @param resp l'objecte resposta que es vol validar.
     * @return {@code true} si la resposta és vàlida.
     * @throws FormatRespostaIncorrecte si la resposta no compleix els requisits específics de format.
     */
    public boolean isRespostaValida(Object resp)throws FormatRespostaIncorrecte, NumberFormatException {
        if (!(resp instanceof  String)) throw new FormatRespostaIncorrecte("Format invalid a " + this.getClass().getName() + ", s'esperava String.");
        String contingut = ((String) resp);

        String[] parts = contingut.split("&");
        ArrayList<String> respostesUsuari = new ArrayList<>(Arrays.asList(parts));

        ArrayList<String> opcions = getOpcions();

        if (!opcions.containsAll(respostesUsuari)) {
            throw new FormatRespostaIncorrecte("Alguna de les respostes NO és una opció valida per a la pregunta: " + getQuestion()+
                    "\nLes opcions son: "+getOpcions()+"\nFormat Resposta: opt1&opt2 (separar amb char '&')");
        }

        return true;
    }

    @Override
    /**
     * Desassocia una resposta d'aquesta pregunta.
     * @param r Resposta que es vol desassociar de la pregunta.
     */
    public void desassociarResposta(Resposta<?> r) {
        if (r instanceof RespostaNoOrdenadaMultiple) respostes.remove((RespostaNoOrdenadaMultiple) r);
    }

    @Override
    /**
    * Retorna totes les respostes associades a aquesta pregunta.
    * @return Una llista amb totes les respostes de tipus RespostaNoOrdenadaMultiple.
    */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<>(respostes);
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
        info.append(aux).append("PreguntaNoOrdenadaMultiple").append(aux).append(getQuestion()).append(aux);
        String ob = String.valueOf(getObligatori());
        info.append(ob).append(aux);

        ArrayList<String> opcions = getOpcions();
        info.append(String.valueOf(opcions.size()));
        for(String s : opcions) info.append(aux).append(s);

        return info.toString();
    }

    @Override
    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaNoOrdenadaMultiple.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaNoOrdenadaMultiple) respostes.add((RespostaNoOrdenadaMultiple) r);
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
            for (Resposta r : respostes) {
                if (r.getUsuari().getUsername().equals(username)) {
                    res += "la resposta es ";
                    res += r.answerToString();
                }
            }
        }
        return res;
    }

}

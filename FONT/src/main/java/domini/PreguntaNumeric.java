package domini;
import java.util.ArrayList;
import Excepcions.*;
/**
 * Representa una pregunta de tipus numèric dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link Pregunta} i implementa
 * el comportament específic per a preguntes on la resposta és un número
 * introduit per l’usuari.</p>
 */
public class PreguntaNumeric extends Pregunta {
    //pq puguem posar al principi aquestes variables a null ha de ser Double i no double
    /**Valor màxim de totes les respostes a aquesta pregunta.*/
    private Double vMax;
    /**Valor mínim de totes les respostes a aquesta pregunta.*/
    private Double vMin;
    /**Llista de respostes numèriques associades a aquesta pregunta.*/
    private ArrayList<RespostaNumeric> respostesNumeric;

    /**
     * Constructor per defecte.
     */
    public PreguntaNumeric() {
        this.vMax = null;
        this.vMin = null;
        this.respostesNumeric = new ArrayList<>();
    }

    /**
     * Constructor de la classe PreguntaNumeric amb els atributs pregunta, obligatori i enquesta
     *
     * @param pregunta String de la pregunta que es vol fer
     * @param obligatori Boolean que indica si la pregunta es obligatoria a contestar o no
     */
    public PreguntaNumeric(String pregunta, boolean obligatori) {
        super(pregunta, obligatori);//constructor classe Pregunta
        this.vMax = null;
        this.vMin = null;
        this.respostesNumeric = new ArrayList<>();
    }

    /**
     * Crea una nova pregunta de tipus numèric.
     * <p>
     * Inicialitza la pregunta amb un identificador, el text de la pregunta
     * i el caràcter obligatori o opcional. Els valors mínim i màxim
     * s’inicialitzen a {@code null} i la llista de respostes es crea buida.
     *
     * @param id identificador únic de la pregunta
     * @param pregunta text de la pregunta
     * @param obligatori indica si la pregunta és obligatòria
     */
    public PreguntaNumeric(int id, String pregunta, boolean obligatori) {
        super(id,pregunta, obligatori);//constructor classe Pregunta
        this.vMax = null;
        this.vMin = null;
        this.respostesNumeric = new ArrayList<>();
    }
    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public void esborrarPregunta() {
        for (RespostaNumeric r : respostesNumeric) {
            r.esborrarResposta();
        }
        respostesNumeric.clear();
    }

    /**
     * Retorna el valor màxim de les respostes d’aquesta pregunta.
     * @return El valor màxim registrat o null si encara no s’ha assignat cap valor.
     */
    public Double getvMax() {
        return vMax;
    }

    /**
     * Retorna el valor mínim de les respostes d’aquesta pregunta.
     * @return El valor mínim registrat o null si encara no s’ha assignat cap valor.
     */
    public Double getvMin() {
        return vMin;
    }

    /**
     * Actualitza el valor màxim de les respostes d’aquesta pregunta.
     * @param vMax Nou valor màxim proposat.
     * Si el valor actual és null o el nou valor és més gran que l’actual,
     * s’actualitza el límit màxim.
     */
    public void setvMax(Double vMax) {
        if (this.vMax == null || vMax > this.vMax) this.vMax = vMax;
    }

    /**
     * Actualitza el valor mínim de les respostes d’aquesta pregunta.
     * @param vMin Nou valor mínim proposat.
     * Si el valor actual és null o el nou valor és més petit que l’actual,
     * s’actualitza el límit mínim.
     */
    public void setvMin(Double vMin) {
        if (this.vMin == null || vMin < this.vMin) this.vMin = vMin;
    }

    /**
     * Constructor buit de la classe PreguntaNumeric
     *
     * @param rUser1 Resposta de l'usuari 1 que es vol comparar
     * @param rUser2 Resposta de l'usuari 2 que es vol comparar
     * @return Distance retorna un double que indica la distancia que hi ha entre les dues respostes dels usuaris.
     * Per tal de calcular la distancia es fa servir la formula: |x1 - x2| / (vMax - vMin). Sent x1 i x2 les respostes dels usuaris,
     * vMax el valor maxim de totes les respostes a la pregunta i vMin el valor minim. En cas de que alguna de les respostes sigui null,
     * es considera que la distancia es 1. En cas de que les dues respostes siguin null, la distancia es 0. En cas de que vMax sigui igual a
     * vMin, considerant que els usuaris només han agafat una opció i per evitar divisio per zero la distancia es directament 0.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        //Mirem condicions inicials, tot i que no haurien de passar
        //Primer, evitem dividir per zero. Despres mirem si alguna de les respostes es null, llavors si les dues son null tornem 0, si nomes una es null tornem 1.
        if (vMax == null || vMin == null) return 0.0;   //alguna cosa ha sortit malament o no hi ha respostes
        else if (rUser1 == null && rUser2 == null) return 0;
        else if (rUser1==null || rUser2==null) return 1;

        //SI VMAX < VMIN ES QUE ALGUNA COSA HA ANAT MALAMENT exc

        RespostaNumeric r1 = (RespostaNumeric) rUser1;
        RespostaNumeric r2 = (RespostaNumeric) rUser2;
        Double x1 = r1.getAnswer();
        Double x2 = r2.getAnswer();
        //Comprovem que cap de les dues respostes sigui null. Mateix cas que amb resposta, nomes que ara amb el resultat de la resposta.
        if (x1 == null && x2 == null) return 0;
        else if (x1==null || x2==null) return 1;

        if (vMax.equals(vMin)) return 0.0;
        //Cost O(1)
        return Math.abs(x1-x2) /  (vMax - vMin);
    }

    /**
     * Mètode per calcular el centroid d'un conjunt de respostes numèriques.
     * El centroid es calcula com la mitjana aritmètica de les respostes no null.
     * Si no hi ha cap resposta vàlida, el centroid serà null.
     *
     * @param respostes Llista d'objectes Resposta&lt;?&gt; que contenen les respostes numèriques.
     * @return Un objecte Resposta&lt;?&gt; de tipus numeric que representa el centroid calculat.
     * Si no hi ha respostes, o totes són null, el centroid serà una RespostaNumeric amb valor null.
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        RespostaNumeric result = new RespostaNumeric(null, this, null);
        if (respostes == null || respostes.isEmpty()) return result;
        double N = respostes.size();

        double suma = 0;
        //Cost O(m) on m es el nombre de usuaris -> num. max de respostes.
        for (Resposta<?> r : respostes) {
            RespostaNumeric r1 = (RespostaNumeric) r;
            if (r1 == null || r1.getAnswer() == null) {
                N -= 1;
            } else suma += r1.getAnswer();
        }

        //Si no hi ha cap resposta, llavors el centroid sera 0.
        if (N == 0) return result;

        result.setAnswer(suma/N);
        //Cost O(m)
        return result;
    }

    /**
     * Crea una nova resposta per a aquesta pregunta de tipus númeric.
     * @param resp objecte que conté la resposta que es vol crear.
     * @param u Usuari que ha respost la pregunta.
     * @return La resposta creada i associada a aquesta pregunta.
     */
    public Resposta<?> crearResposta(Object resp,Usuari u) {
        Double respostadouble = Double.valueOf(String.valueOf(resp));
        setvMax(respostadouble);
        setvMin(respostadouble);
        RespostaNumeric resposta = new RespostaNumeric(respostadouble, this, u);
        respostesNumeric.add(resposta);
        return resposta;
    }

    /**
     * Verifica si una resposta és vàlida segons les regles de la pregunta.
     * @param resp l'objecte resposta que es vol validar.
     * @return {@code true} si la resposta és vàlida.
     * @throws FormatRespostaIncorrecte si la resposta no compleix els requisits específics de format.
     */
    public boolean isRespostaValida(Object resp)throws NumberFormatException {
        try {
            Double.valueOf(String.valueOf(resp));
            return true;
        } catch (NumberFormatException e) {
            // Capturem l'error i el rellancem amb un missatge més clar
            throw new NumberFormatException("El valor introduït ('" + resp + "') no és un format numèric vàlid per la pregunta "+getQuestion());
        }
    }

    @Override
    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaNumeric.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaNumeric) respostesNumeric.add((RespostaNumeric) r);
    }

    @Override
    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     * @return Una llista amb totes les respostes de tipus RespostaNumeric.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<Resposta<?>>(respostesNumeric);
    }

    @Override
    /**
     * Desassocia una resposta d'aquesta pregunta.
     * @param r Resposta que es vol desassociar de la pregunta.
     */
    public void desassociarResposta(Resposta<?> r) {
        if (r instanceof RespostaNumeric) respostesNumeric.remove((RespostaNumeric) r);

        if(respostesNumeric.isEmpty()){
            vMax = null;
            vMin = null;
        }
        else{
            Double vMinL = vMax;
            Double vMaxL = vMin;
            Double asw;
            for(RespostaNumeric r2 : respostesNumeric) {
                asw = r2.getAnswer();
                if(asw < vMinL)vMinL = asw;
                if(asw > vMaxL)vMaxL = asw;
            }
            vMin = vMinL;
            vMax = vMaxL;
        }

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
        info.append(aux).append("PreguntaNumeric").append(aux).append(getQuestion()).append(aux).append(ob);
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
            for (Resposta r : respostesNumeric) {

                if (r.getUsuari().getUsername().equals(username)) {
                    res += " la resposta es";
                    res += " " + r.answerToString();
                }
            }
        }
        return res;
    }
}

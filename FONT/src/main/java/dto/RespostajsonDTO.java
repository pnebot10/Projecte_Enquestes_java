package dto;

import java.util.Set;
import java.util.HashSet;

public class RespostajsonDTO {
        private String resposta;

        public RespostajsonDTO(String resposta) {
            this.resposta = resposta;
        }

        public String getResposta() { return resposta;}

    /**
     * Converteix una representació en format "res1&res2&res3"
     * a un vector (ArrayList) de Strings.
     *
     * @return Llista de respostes en format String
     */
    public Set<String> getRespostaToSet() {
        Set<String> res = new HashSet<>();
        if (resposta == null || resposta.isEmpty()) return res;
        String[] parts = resposta.split("&");
        for (String p : parts) {
            res.add(p);
        }
        return res;
    }

}

import controladors.CtrlDomini;
import controladors.CtrlPregunta;
import domini.Enquesta;
import domini.Resposta;
import domini.Usuari;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/*
public class TestFuncionalitatResposta {

    import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import domini.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

    public class TestFuncionalitatAnalisi {
        private CtrlDomini ctrlDomini;
        private CtrlPersistencia ctrlPersistencia;
        private Resposta<?> r;
        Usuari u;
        private Enquesta enquesta;

        // Usuaris
        @Before
        public void setUp() {
            ArrayList<String> opcionsord = new ArrayList<String>;
            opcionsord.add("malament");
            opcionsord.add("normal");
            opcionsord.add("be");
            Set<String> opcionsnoordun = new Set<String>;
            opcionsnoordun.add("Barça");
            opcionsnoordun.add("Madrid");
            opcionsnoordun.add("Betis");
            Set<String> oc = new Set<String>;
            oc.add("Macarrons");
            oc.add("Calçots");
            oc.add("Pa amb fuet");
            ctrlDomini = CtrlDomini.getInstance();
            ctrlPersistencia = CtrlPersistencia.getInstance();
            ctrlDomini.inicialitzar();
            ctrlPersistencia.inicialitzar();
            ctrlDomini.crearUsuari("testUser", "1234");
            ctrlDomini.iniciarSessio("testUser", "1234");
            u = ctrlPersistencia.getUsuari("testUser");
            ctrlDomini.crearEnquestaBuida("Test", "Descripcio");
            ctrlDomini.crearPreguntaText("Nom?", true);
            ctrlDomini.crearPreguntaNumeric("Anys?", true);
            ctrlDomini.crearPreguntaOrdenada("Com estas", true, opcionsord);
            ctrlDomini.crearPreguntaNoOrdenadaUnica("Quin equip t'agrada més",true,opcionsnoordun);
            ctrlDomini.crearPreguntaNoOrdenadaMultiple("Quins plats t'agraden",true, oc);
            enquesta = ctrlPersistencia.getEnquesta(0);

        }
        public void testRespondreEnquestaCorrectament() {
            // Obtenim les preguntes de l’enquesta actual
            List<PreguntaDTO> preguntes = ctrlDomini.getPreguntesDeEnquestaActual();
            assertFalse("No s'ha creat cap pregunta", preguntes.isEmpty());
            PreguntaDTO p = preguntes.get(0);

            // Creem la resposta
            RespostaDTO respostaDTO1 = new RespostaDTO(
                    p.getIdPregunta(),
                    p.getTipus(),
                    "Arnau",
                    u.getUsername()
            );

            ctrlDomini.respondrePregunta(respostaDTO1);
            r = ctrlPersistencia.getResposta("testUser",p.getIdPregunta(),enquesta.getId());


            assertTrue("La resposta no s'ha desat correctament", existeix);
        }

}
*/
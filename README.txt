----------------------------LLEGIR AQUEST FITXER ABANS D'USAR EL PROGRAMA---------------------------------


----- COM COMPILAR I EXECUTAR EL PROGRAMA -----


----- FORMAT D'IMPORTAR I EXPORTAR ENQUESTES -----
    En el moment de importar i exportar una enquesta té el mateix format que es descriu a continuació:
    Es un text pla (.txt) amb un text sense cap salt de linia. Aquest text separa els diferents camps amb la convinacio de caracters
    "/_/" ja que creiem que és una combinació que no s'utilitzara entre els atributs per crear una enquesta.
    Així dons, el format es el seguent:
        NomEnquesta/_/DescripcioEnquesta/_/TipusPregunta1/_/Pregunta1/_/TipusPregunta2/_/Pregunta2/_/.../_/TipusPreguntaN/_/PreguntaN
    On: el tipus de pregunta pot ser:
        - PreguntaText
        - PreguntaNumeric
        - PreguntaNoOrdenadaMultiple
        - PreguntaNoOrdenadaUnica
        - PreguntaOrdenada
    Donades les tres darreres preguntes, com que tenen opcions ens es necessari un nombre que ens indiqui el numero de opcions i tots les opcions que te.
    Així doncs, el format per aquestes preguntes es el seguent:
        - PreguntaNoOrdenadaMultiple:
            PreguntaNoOrdenadaMultiple/_/Pregunta/_/NumOpcions/_/Opcio1/_/Opcio2/_/.../_/OpcioN
        - PreguntaNoOrdenadaUnica:
            PreguntaNoOrdenadaUnica/_/Pregunta/_/NumOpcions/_/Opcio1/_/Opcio2/_/.../_/OpcioN
        - PreguntaOrdenada:
            PreguntaOrdenada/_/Pregunta/_/NumOpcions/_/Opcio1/_/Opcio2/_/.../_/OpcioN
        - PreguntaText:
            PreguntaText/_/Pregunta
        - PreguntaNumeric:
            PreguntaNumeric/_/Pregunta

----- FORMAT D'IMPORTAR I EXPORTAR RESPOSTES -----

---- ANOTACIONS I DESCISONS PRESES RELLEVANTS ----

 - Un usuari que te el rol de CREADOR d'una enquesta pot modificar-la i eliminar-la, es com si tingués assignats per defecte el rol RESPONENT i MODIFICADOR.
 - Un usuari que te el rol de MODIFICADOR d'una enquesta pot modificar-la pero no eliminar-la ni respondre-la.
 - Un usuari que te el rol de RESPONENT d'una enquesta pot respondre-la pero no modificar-la ni eliminar-la.

 - Tots els documents .txt i el que es mostra en pantalla esta escrit sense accents ni dieresis, per evitar problemes.
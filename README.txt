----------------------------LLEGIR AQUEST FITXER ABANS D'USAR EL PROGRAMA---------------------------------

El nostre projecte esta a la branca de master en el repositori de gitlab.

----- COM COMPILAR I EXECUTAR EL PROGRAMA -----
    Desde la carpeta FONT, on tenim els gradlew.bat i gradlew.sh, podem executar les seguents comandes per compilar,
    netejar...
    A windows (powershell):
    ./gradlew.bat build: per compilar tot el codi, executar els testos generar el .jar principal de l'aplicacio.

    ./gradlew.bat buildDrivers: per compilar el codi i generar per cada driver el seu .jar a la seva carpeta
    del directori EXE.

    ./gradlew.bat test: executa tots els tests.

    ./gradlew.bat clean: Elimina tots els arxius generats (tota la carpeta build i els arxius .jar de cada driver
    a la carpeta EXE).


    A linux:
    ./gradlew build: per compilar tot el codi, executar els testos generar el .jar principal de l'aplicacio

    ./gradlew buildDrivers: per compilar el codi i generar per cada driver el seu .jar a la seva carpeta
    del directori EXE.

    ./gradlew test: executa tots els tests

    ./gradlew clean:  Elimina tots els arxius generats (tota la carpeta build i els arxius .jar de cada driver
    a la carpeta EXE).

    Per executar:

    java -jar driverEnquesta.jar

    I si el volem executar amb una entrada a un fitxer de test

    java -jar driverEnquesta.jar < provaEnquestaNova2.txt

Us del makefile:
    make exe_DriverAnalitzaEnquesta: per executar el driver AnalitzaEnquesta
    make exe_DriverEnquesta: per executar el driver Enquesta
    make exe_DriverRespostes: per executar el driver Respostes
    make exe_DriverRol: per executar el driver Rol
    make exe_DriverUsuari: per executar el driver Usuari
    make build: per compilar tot el codi, executar els testos generar el .jar principal de l'aplicacio
    make buildDrivers: per compilar el codi i generar per cada driver el seu .jar a la seva carpeta
    del directori EXE.
    make clean: Elimina tots els arxius generats (tota la carpeta build i els arxius .jar de cada driver
    a la carpeta EXE).
----- FORMAT D'IMPORTAR I EXPORTAR ENQUESTES -----
    En el moment de importar i exportar una enquesta te el mateix format que es descriu a continuacio:
    Es un text pla (.txt) amb un text sense cap salt de linia. Aquest text separa els diferents camps amb la combinacio de caracters
    "/_/" ja que creiem que no s'utilitzara entre els atributs per crear una enquesta.
    Aixi dons, el format es el seguent:
        NomEnquesta/_/DescripcioEnquesta/_/TipusPregunta1/_/Pregunta1/_/TipusPregunta2/_/Pregunta2/_/.../_/TipusPreguntaN/_/PreguntaN
    On: el tipus de pregunta pot ser:
        - PreguntaText
        - PreguntaNumeric
        - PreguntaNoOrdenadaMultiple
        - PreguntaNoOrdenadaUnica
        - PreguntaOrdenada
    Donades les tres darreres preguntes, com que tenen opcions ens es necessari un nombre que ens indiqui el numero de opcions i tots les opcions que te.
    Aixi doncs, el format per aquestes preguntes es el seguent:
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
    En el moment de importar i exportar una resposta a una enquesta te el mateix format que es descriu a continuacio:
    Es un text pla (.txt) amb un text sense cap salt de linia, que sera una unica resposta a una enquesta,
    per a l'usuari que estigui fent l'accio en aquell moment. Aquest text separa els diferents camps amb la combinacio de caracters
    "/_/" ja que creiem que no s'utilitzara entre els atributs per respondre una enquesta i volem seguir la mateixa linia d'importar.
    Aixi dons, el format es el seguent:
        idPregunta1/_/resposta1/_/idPregunta2/_/resposta2.../_/idPreguntaN/_/respostaN
    On: el tipus de resposta pot ser(respectivament als tipus de preguntes esmentades anteriorment):
        - RespostaText
        - RespostaNumeric
        - RespostaNoOrdenadaMultiple
        - RespostaNoOrdenadaUnica
        - RespostaOrdenada
    Aixi doncs, el format per aquestes preguntes es el seguent:
        En el cas de les respostes Ordenades i NoOrdenades, s'ha de posar opcions valides de la pregunta idPregunta corresponent
        - RespostaNoOrdenadaMultiple:
            En aquest cas les respostes, com que poden ser mes d'una opcio les separem amb el char '&'
            idPreguntaNoOrdenadaMultiple/_/Opcio1&Opcio2
        - RespostaNoOrdenadaUnica:
            idPreguntaNoOrdenadaUnica/_/Opcio1
        - RespostaOrdenada:
            idPreguntaOrdenada/_/Opcio1
        - RespostaText:
            PreguntaText/_/Text(Qualsevol cosa que valgui com a String)
        - RespostaNumeric:
            S'ha de respondre amb un valor numeric, pot ser decimal
            PreguntaNumeric/_/

---- ANOTACIONS I DESCISONS PRESES RELLEVANTS ----

 - Un usuari que te el rol de CREADOR d'una enquesta pot modificar-la i eliminar-la, es com si tingués assignats per defecte el rol RESPONENT i MODIFICADOR.
 - Un usuari que te el rol de MODIFICADOR d'una enquesta pot modificar-la pero no eliminar-la ni respondre-la.
 - Un usuari que te el rol de RESPONENT d'una enquesta pot respondre-la pero no modificar-la ni eliminar-la.

 - Tots els documents .txt i el que es mostra en pantalla esta escrit sense accents ni dieresis, per evitar problemes.
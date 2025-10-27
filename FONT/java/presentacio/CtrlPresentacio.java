package presentacio;

import controladors.CtrlDomini;


public class CtrlPresentacio {

    private static CtrlPresentacio singletonObject;
    private CtrlDomini ctrlDomini;


    private CtrlPresentacio() {
        // Codi per inicialitzar el controlador de presentació
        inicialitzar();
    }

    public static CtrlPresentacio getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlPresentacio();
        }
        return singletonObject;
    }

    public void inicialitzar() {
        ctrlDomini = CtrlDomini.getInstance();
    }
}

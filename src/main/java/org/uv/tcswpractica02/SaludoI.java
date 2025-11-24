package org.uv.tcswpractica02;

import java.util.logging.Logger;

/**
 *
 * @author luis
 */
public class SaludoI implements IMensaje {
    
    

    public void imprimir() {
        Logger.getLogger(SaludoI.class.getName()).info("Hola Mundo!!");
    }
    
}


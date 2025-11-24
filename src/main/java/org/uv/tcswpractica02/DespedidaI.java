package org.uv.tcswpractica02;

import java.util.logging.Logger;


public class DespedidaI implements IMensaje{

    public void imprimir() {
        Logger.getLogger(DespedidaI.class.getName()).info("Adios Mundo! :(");
    }
    
    
}


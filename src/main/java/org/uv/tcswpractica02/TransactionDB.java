package org.uv.tcswpractica02;

import java.sql.Connection;

/**
 *
 * @author luis
 */
public abstract class TransactionDB<T,ID>{
    protected T pojoDB;
    protected TransactionDB(T pojoDB){
        this.pojoDB=pojoDB;
    }
    
    public abstract boolean execute(Connection con);
    
}

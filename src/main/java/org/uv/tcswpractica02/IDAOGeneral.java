package org.uv.tcswpractica02;

import java.util.List;

public interface IDAOGeneral <T,I>{
    public boolean guardar(T pojo);
    public T eliminar(I id);
    public T modificar(T pojo, I id);
    public T findByID(I id);
    public List<T> findAll();
    
}

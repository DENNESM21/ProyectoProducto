package com.esfot.epn.proyectotalleres.proyectoproducto.modelo;


import java.util.Map;

public interface Crud {
    public Map<Integer, Producto> seleccionarTodo();
    public Producto buscar(String codigo);
    public void insertar(Producto producto);
    public void actualizar(Producto producto);
    public void eliminar(int id);
}


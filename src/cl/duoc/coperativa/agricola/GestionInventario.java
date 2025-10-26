package cl.duoc.coperativa.agricola;

import java.util.ArrayList;
import java.util.List;

public class GestionInventario {
    
    // LISTA QUE ALMACENA LOS PRODUCTOS DEL INVENTARIO 
    List<ProductoAgricola> productos = new ArrayList<>();
    
    // ARREGLO CON NOMBRES DE PRODUTOS
    private String[] listaProductos = {"Mango", "Maracuya"};
    
    // CANTIDAD SEGUN PRODUCTOS DE LA LISTA 
    private int cantidad = listaProductos.length;
    
    public void inicializarInventario(){
        
        for (int i = 0; i < cantidad; i++){
            String nombreCadaProducto = listaProductos[i];
            
            // SE CREA EL NUEVO OBJETO PRODUCTO 
            ProductoAgricola producto = new ProductoAgricola(nombreCadaProducto, i+ 1, true, 3000);  
            productos.add(producto);
        } 
        
        // IMPRESION DE CANTIDAD DE PRODUCTOS EN INVENTARIO 
        System.out.println(this.productos.size() + " productos en inventario");
    }
    
    public void mostrarInventario(){
        for (ProductoAgricola listaProductos : this.productos){
            System.out.println(listaProductos.toString());
        }    
    }
}

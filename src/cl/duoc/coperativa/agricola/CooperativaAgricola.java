package cl.duoc.coperativa.agricola;

public class CooperativaAgricola {
    
    public static void main(String[] args){
        
        mostrarEncabezado();

        GestionInventario gestor = new GestionInventario();

        gestor.inicializarInventario();
        gestor.mostrarInventario();
    }
    
    private static void mostrarEncabezado(){
    
        System.out.println("=================================");
        System.out.println("INVENTARIO DE PRODUCTOS AGRICOLAS");
        System.out.println("=================================");
    }
}

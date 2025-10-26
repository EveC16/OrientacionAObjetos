package cl.duoc.coperativa.agricola;

public class ProductoAgricola {
    // ATRIBUTOS DEL OBJETO PROTEGIDOS 
    private String nombre;
    private int codigo;       
    private double precio;
    private boolean estado;

    // CONSTRUCTOR VACIO PARA ASIGNAR VALORES SEGUN CORRESPONDA 
    public ProductoAgricola() {
    }

    // CONSTRUCTOR CON TODOS LOS PARAMETROS PARA INICIALIZAR LOS ATRIBUTOS 
    public ProductoAgricola(String nombre, int codigo, boolean estado, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estado = estado;
        this.precio = precio;
    }
    
    // METODOS PUBLICOS PARA ACCEDER A LOS ATRIBUTOS DE FORMA SEGURA 
    public String getNombre() {
        return nombre;
    }
    
    // METODOS PUBLICOS PARA MODIFICAR LOS ATRIBUTOS DE FORMA SEGURA 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public boolean isEstado() {
        return estado;
    }
    
    // METODO PARA MOSTRAR SI HAY STOCK DEL PRODUCTO A NO 
    public String getEstadoProducto(){
        if (this.isEstado()){
            return "disponible";
        } else{
            return "sin stock";
        }
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto {" + "Nombre del producto: " + nombre + ", Codigo: " + codigo + ", Precio por kilogramo: $" + precio + ", Estado: " + getEstadoProducto() + '}';
    }  
}

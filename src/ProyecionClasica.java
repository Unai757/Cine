public class ProyecionClasica extends Proyeccion{
    //Creamos el constructor llamando a la superclase y reescribiendo el método de calcular precio
    public ProyecionClasica(String titulo, double precio, String horario) {
        super(titulo, precio, horario);

    }
    @Override
    public double calcularPrecio(){
        return getPrecio();
    }

}


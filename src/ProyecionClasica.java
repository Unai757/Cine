public class ProyecionClasica extends Proyeccion{
    public ProyecionClasica(String titulo, double precio, String horario) {
        super(titulo, precio, horario);

    }
    @Override
    public double calcularPrecio(){
        return getPrecio();
    }

}


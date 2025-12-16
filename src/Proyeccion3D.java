public class Proyeccion3D extends Proyeccion {
private double recargo;

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public Proyeccion3D(String titulo, double precio, String horario, double recargo) {
        super(titulo, precio, horario);
        this.recargo=recargo;
    }

    @Override
    public double calcularPrecio() {
        return getPrecio()+getRecargo();
    }
}

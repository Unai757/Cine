public class Proyeccion3D extends Proyeccion {
    //Agregamos la variable recargo, ya que si la Proyeccion es 3D se añade un recargo al precio
private double recargo;

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }
//Creamos los getter y setter y añadimos el constructor de esta clase
    public Proyeccion3D(String titulo, double precio, String horario, double recargo) {
        super(titulo, precio, horario);
        this.recargo=recargo;
    }
//Sobreescribimos el método de calcular el precio haciendo que devuelva el precio ya calculado que es precio mas recargo
    @Override
    public double calcularPrecio() {
        return getPrecio()+getRecargo();
    }
}

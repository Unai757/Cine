public abstract class Proyeccion {
    //Creamos las variables de la clase abstracta
    private String titulo;
    private double precio;


    private String horario;

   //Creamos la variable asientos haciendola estatica
    private static boolean[] asientos = new boolean[50];
//Creamos los getters y setters
    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;

    }
//Creamos el constructor
    public Proyeccion(String titulo, double precio, String horario) {
        this.titulo = titulo;
        this.precio = precio;
        this.horario = horario;

    }


//Creamos el método abstracto para que sea sobreescrito por las demas clases
    public abstract double calcularPrecio();
//Creamos el método reservarAsiento para que dependiendo del asiento que demos lo guarde en la posicion del array que queramos dependiendo del numero que se elija
    public void reservarAsiento(int numeroAsiento) throws AsientoNoDisponibleException {
        if (numeroAsiento < 1 || numeroAsiento > asientos.length) {
            throw new AsientoNoDisponibleException("Ese asiento no existe");

        }
        if (asientos[numeroAsiento - 1]) {
            throw new AsientoNoDisponibleException("Ese asiento ya esta ocupado");
        }
        asientos[numeroAsiento - 1] = true;
        System.out.println("Asiento " + numeroAsiento + " ha sido reservado");
        System.out.println("Tienes que pagar " + calcularPrecio());
    }
//Creamos este método para que muestre si el asiento está ocupado con una x o si no está ocupado una O
    public static void MostrarAsiento() {
        for (boolean asiento : asientos) {
            if (asiento) {
                System.out.print("X");
            } else {
                System.out.print("O");

            }


        }
    }
}

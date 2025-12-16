public abstract class Proyeccion {
    private String titulo;
    private double precio;


    private String horario;

    private static boolean[] asientos = new boolean[50];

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

    public Proyeccion(String titulo, double precio, String horario) {
        this.titulo = titulo;
        this.precio = precio;
        this.horario = horario;

    }

    public void setPrecio(double precio) {
        this.precio = precio;

    }

    public abstract double calcularPrecio();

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

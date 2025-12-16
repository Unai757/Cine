import java.util.Scanner;


public class MainCine {
    public static void main(String[] args) {
        int opcion;
        boolean mostrarSala;
        Scanner scanner = new Scanner(System.in);


        //Creamos las dos proyecciones
        ProyecionClasica proyeccion1 = new ProyecionClasica("Shrek 2", 12, "Mañana");
        Proyeccion3D proyeccion2 = new Proyeccion3D("Cars 3", 12, "tarde", 5);



        do {
            System.out.println(" ");
            System.out.println("Que quieres hacer?");
            System.out.println("1.Proyeccion por la mañana " + proyeccion1.getTitulo());
            System.out.println("2.Proyeccion por la tarde " + proyeccion2.getTitulo());
            System.out.println("3.salir");
            opcion = scanner.nextInt();
            scanner.nextLine();
            //Creamos esta variable sin inicializarla ya que decidiremos si es de mañana o de tarde mas adelante


            switch (opcion) {
                case 1:
                    gestionarReserva(proyeccion1);
                    System.out.println("¿Quieres mostrar la distribucion de la sala? (True/False)");
                     mostrarSala=scanner.nextBoolean();
                    if (mostrarSala){
                        Proyeccion.MostrarAsiento();
                    }
                    break;

                case 2:
                    gestionarReserva(proyeccion2);
                    System.out.println("¿Quieres mostrar la distribucion de la sala? (True/False)");
                    mostrarSala=scanner.nextBoolean();
                    if (mostrarSala){
                        Proyeccion.MostrarAsiento();
                    }

                    break;
                case 3:
                    System.out.println("Saliendo..");
                    break;


            }


        } while (opcion != 3);
    }

    public static void gestionarReserva(Proyeccion proyeccion) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Reservando para: " + proyeccion.getTitulo());
        System.out.print("Introduce asiento: ");
        int asiento = scanner.nextInt();
        scanner.nextLine();

        try {
            proyeccion.reservarAsiento(asiento);
            System.out.println("Reserva realizada con éxito.");
        } catch (AsientoNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
    /*public static void MostrarAsiento(){
        for (boolean asiento : asientos) {
            if (asiento) {
                System.out.println("X");
            } else {
                System.out.println("O");
            }
        }*/
    }

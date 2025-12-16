//Creamos la excepcion personalizada
public class AsientoNoDisponibleException extends RuntimeException {
    public AsientoNoDisponibleException(String message) {
        super(message);
    }
}

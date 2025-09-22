package co.empresa.gestionservice.delivery.exceptions;

public class NoEncontradoException extends RuntimeException {
    public NoEncontradoException(Long id) {
        super("Pedido con ID " + id + " no encontrado");
    }
}

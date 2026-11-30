package view;

// Punto de referencia de la paleta: una temperatura y su color (canales de 0 a 255).
// DTO: solo transporta datos.
public record ColorTargetDTO(int temperatura, int alpha, int red, int green, int blue) {
}
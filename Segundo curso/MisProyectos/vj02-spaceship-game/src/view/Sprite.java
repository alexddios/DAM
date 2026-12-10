package view;

import java.awt.image.BufferedImage;

/**
 * Lo que el lienzo necesita para pintar un objeto. Es de la vista porque lleva la imagen ya cargada.
 *
 * @param imagen              imagen que se pinta
 * @param dinamicObjectX      x de su esquina de arriba a la izquierda, en píxeles
 * @param dinamicObjectY      y de su esquina de arriba a la izquierda, en píxeles
 * @param dinamicObjectAngulo giro en grados alrededor de su centro
 * @param dinamicObjectSize   lado del cuadrado en el que se pinta, en píxeles
 */
public record Sprite(BufferedImage imagen, int dinamicObjectX, int dinamicObjectY, double dinamicObjectAngulo, int dinamicObjectSize) {
}

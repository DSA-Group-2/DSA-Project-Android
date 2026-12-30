package dsa.upc.edu.listapp;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

public class ColorPelo {

    // Colores disponibles
    public static final int CASTANO = 0;
    public static final int NEGRO = 1;
    public static final int RUBIO = 2;
    public static final int PELIRROJO = 3;
    public static final int MORADO = 4;

    // Nombres que aparecerán en la personalización
    public static final String[] NOMBRES = {
            "Castaño",
            "Negro",
            "Rubio",
            "Pelirrojo",
            "Morado"
    };

    // Constructor privado
    private ColorPelo() {
    }

    // Aplicar el color seleccionado a una capa del pelo
    public static void aplicarColor(ImageView imagen, int color) {

        if (imagen == null) {
            return;
        }

        ColorMatrix matriz;

        switch (color) {

            case NEGRO:

                matriz = new ColorMatrix(new float[]{
                        0.35f, 0, 0, 0, 10.4f,
                        0.32f, 0, 0, 0, 15.88f,
                        0.36f, 0, 0, 0, 25.24f,
                        0, 0, 0, 1, 0
                });

                break;

            case RUBIO:

                matriz = new ColorMatrix(new float[]{
                        2.45f, 0, 0, 0, -23.2f,
                        1.90f, 0, 0, 0, -9.4f,
                        0.82f, 0, 0, 0, 17.88f,
                        0, 0, 0, 1, 0
                });

                break;

            case PELIRROJO:

                matriz = new ColorMatrix(new float[]{
                        2.25f, 0, 0, 0, -20f,
                        0.88f, 0, 0, 0, 6.92f,
                        0.30f, 0, 0, 0, 26.2f,
                        0, 0, 0, 1, 0
                });

                break;

            case MORADO:

                matriz = new ColorMatrix(new float[]{
                        1.40f, 0, 0, 0, -6.4f,
                        0.65f, 0, 0, 0, 10.6f,
                        2.10f, 0, 0, 0, -2.6f,
                        0, 0, 0, 1, 0
                });

                break;

            case CASTANO:
            default:

                // Recuperar el color original del XML
                imagen.clearColorFilter();
                return;
        }

        imagen.setColorFilter(
                new ColorMatrixColorFilter(matriz)
        );
    }

    // Aplicar el mismo color a las dos capas del pelo
    public static void aplicarColorCompleto(
            ImageView peloDelantero,
            ImageView peloTrasero,
            int color) {

        aplicarColor(peloDelantero, color);
        aplicarColor(peloTrasero, color);
    }
}
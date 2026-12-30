package dsa.upc.edu.listapp;

import android.content.Context;
import android.content.SharedPreferences;

public class AvatarManager {

    private final SharedPreferences preferences;

    private final String usuario;

    public AvatarManager(Context context, String usuario) {

        if (usuario == null || usuario.trim().isEmpty()) {
            throw new IllegalArgumentException("Usuario no válido");
        }

        this.usuario = usuario;

        preferences = context.getSharedPreferences(
                "avatares",
                Context.MODE_PRIVATE
        );
    }

    private String clave(String campo) {

        return usuario + "_" + campo;
    }

    public void guardarAvatar(
            int personaje,
            int piel,
            int peinado,
            int colorPelo,
            int chaqueta,
            int pantalon,
            int accesorio
    ) {

        preferences.edit()
                .putInt(clave("personaje"), personaje)
                .putInt(clave("piel"), piel)
                .putInt(clave("peinado"), peinado)
                .putInt(clave("colorPelo"), colorPelo)
                .putInt(clave("chaqueta"), chaqueta)
                .putInt(clave("pantalon"), pantalon)
                .putInt(clave("accesorio"), accesorio)
                .putBoolean(clave("avatarCreado"), true)
                .apply();
    }

    public boolean tieneAvatar() {

        return preferences.getBoolean(
                clave("avatarCreado"),
                false
        );
    }

    public int getPersonaje() {

        return preferences.getInt(
                clave("personaje"),
                0
        );
    }

    public int getPiel() {

        return preferences.getInt(
                clave("piel"),
                1
        );
    }

    public int getPeinado() {

        return preferences.getInt(
                clave("peinado"),
                getPersonaje() == 0 ? 0 : 2
        );
    }

    public int getColorPelo() {

        return preferences.getInt(
                clave("colorPelo"),
                0
        );
    }

    public int getChaqueta() {

        return preferences.getInt(
                clave("chaqueta"),
                0
        );
    }

    public int getPantalon() {

        return preferences.getInt(
                clave("pantalon"),
                0
        );
    }

    public int getAccesorio() {

        return preferences.getInt(
                clave("accesorio"),
                0
        );
    }
}
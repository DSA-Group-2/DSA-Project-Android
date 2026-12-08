package dsa.upc.edu.listapp.github;

import android.content.Context;
import android.content.SharedPreferences;
public class SessionManager {
    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE);
    }
    public void guardar(String username) {
        prefs.edit().putString("username", username).apply();
    }
    public String getUsername() {
        return prefs.getString("username", null);
    }
    public void cerrar() {
        prefs.edit().clear().apply();
    }
}

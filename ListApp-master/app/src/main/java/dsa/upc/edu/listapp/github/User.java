package dsa.upc.edu.listapp.github;
import java.util.HashMap;

public class User {
    private String username;
    private String email;
    private String password;
    private double dinero;
    private HashMap<String, Integer> inventario;

    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
    public double getDinero() { return dinero; }
    public String getUsername() { return username; }
    public HashMap<String, Integer> getInventario() { return inventario; }
}
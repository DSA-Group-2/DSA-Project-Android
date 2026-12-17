package dsa.upc.edu.listapp.github;
public class ForoMensaje {
    public int id;
    public String username;
    public String texto;
    public String fecha;

    public ForoMensaje() {}

    public ForoMensaje(String username, String texto) {
        this.username = username;
        this.texto = texto;
        //id y fechas en server
    }
}

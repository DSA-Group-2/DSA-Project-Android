package dsa.upc.edu.listapp.github;

public class Insignia {
    public final String name;
    public final String avatar;

    public Insignia(String name, String avatar) {
        this.name = name;
        this.avatar = avatar;
    }

    @Override
    public String toString() {
        return name+" ("+avatar+")";
    }
}
package entities;

import java.util.Set;

public class Lector extends Usuario{
    public Set<String> getTemasFavoritos() {
        return temasFavoritos;
    }

    public void setTemasFavoritos(Set<String> temasFavoritos) {
        this.temasFavoritos = temasFavoritos;
    }

    private Set<String> temasFavoritos;

    // To String
    @Override
    public String toString() {
        return "Lector{" +
                "temasFavoritos=" + temasFavoritos +
                "} " + super.toString();
    }
}

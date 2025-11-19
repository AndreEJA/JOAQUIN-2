package entities;

public class Administrador extends Usuario {
    public int getNivelDeAcceso() {
        return nivelDeAcceso;
    }

    public void setNivelDeAcceso(int nivelDeAcceso) {
        this.nivelDeAcceso = nivelDeAcceso;
    }

    private int nivelDeAcceso;

    // To String
    @Override
    public String toString() {
        return "Administrador{" +
                "nivelDeAcceso=" + nivelDeAcceso +
                "} " + super.toString();
    }
}

package entities;

import java.util.*;

public class Editor extends Usuario {
    public List<String> getSeccionesAsignadas() {
        return seccionesAsignadas;
    }

    public void setSeccionesAsignadas(List<String> seccionesAsignadas) {
        this.seccionesAsignadas = seccionesAsignadas;
    }

    private List<String> seccionesAsignadas = new ArrayList<>();

    // To String
    @Override
    public String toString() {
        return "Editor{" +
                "seccionesAsignadas=" + seccionesAsignadas +
                "} " + super.toString();
    }
}

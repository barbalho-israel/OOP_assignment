package classesatributos;

import java.io.Serial;
import java.io.Serializable;

public class Local implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String nome;
    private double latitude;
    private double longitude;

    public Local(String nome, double latitude, double longitude) {
        this.nome = nome;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getNome() {
        return nome;
    }
    public double getLongitude() {
        return longitude;
    }
    public double getLatitude() {
        return latitude;
    }
}

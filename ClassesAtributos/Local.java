public class Local {

    private String nome;
    private double latitude;
    private double longitude;

    public Local(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }
    public double getLongitude() {
        return longitude;
    }
    public String getNome() {
        return nome;
    }
}

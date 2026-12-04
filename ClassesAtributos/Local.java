public class Local {

    private String nome;
    private double latitude;
    private double longitude;

<<<<<<< HEAD
    public Local(double latitude, double longitude) {
=======
    public Local(String nome, double latitude, double longitude) {
        this.nome = nome;
>>>>>>> 7c97e20c5ebe2b26e3542b41434273fcb9849740
        this.latitude = latitude;
        this.longitude = longitude;
    }

<<<<<<< HEAD
    public double getLatitude() {
        return latitude;
=======
    public String getNome() {
        return nome;
>>>>>>> 7c97e20c5ebe2b26e3542b41434273fcb9849740
    }
    public double getLongitude() {
        return longitude;
    }
<<<<<<< HEAD
    public String getNome() {
        return nome;
=======
    public double getLatitude() {
        return latitude;
>>>>>>> 7c97e20c5ebe2b26e3542b41434273fcb9849740
    }
}

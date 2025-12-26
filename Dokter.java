public class Dokter extends Orang {
    private double tarif;

    public Dokter(String nama, String id, double tarif) {
        super(nama, id);
        this.tarif = tarif;
    }

    @Override
    public String getRole() { return "Dokter"; }
    public double getTarif() { return tarif; }
    public String getNama() { return nama; }
}
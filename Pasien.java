import java.util.Date;
import java.text.SimpleDateFormat;

public class Pasien extends Orang {
    private Date tanggalLahir;
    private String keluhan;

    public Pasien(String nama, String id, Date tanggalLahir, String keluhan) {
        super(nama.toUpperCase(), id); 
        this.tanggalLahir = tanggalLahir;
        this.keluhan = keluhan;
    }

    @Override
    public String getRole() { return "Pasien"; }

    public String getInfoLengkap() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
        return "ID: " + id + " | Nama: " + nama + " | Tgl Lahir: " + sdf.format(tanggalLahir) + " | Keluhan: " + keluhan;
    }

    // Getter
    public String getNama() { return nama; }
    public String getId() { return id; }
    public Date getTanggalLahir() { return tanggalLahir; }
    public String getKeluhan() { return keluhan; }
}
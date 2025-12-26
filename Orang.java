public abstract class Orang {
    protected String nama;
    protected String id;

    public Orang(String nama, String id) {
        this.nama = nama;
        this.id = id;
    }
    
    public abstract String getRole();
}

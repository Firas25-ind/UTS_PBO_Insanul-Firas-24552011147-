// Subclass
public class NasabahKesehatan extends Nasabah {
    private String jenisPerawatan;
    private double biayaPerbulan;

    public NasabahKesehatan(String id, String nama, int umur, String jk, String alamat,
                            String jenisPerawatan, double biayaPerbulan) {
        super(id, nama, umur, jk, alamat);
        this.jenisPerawatan = jenisPerawatan;
        this.biayaPerbulan = biayaPerbulan;
    }

    public String getJenisPerawatan() { return jenisPerawatan; }
    public void setJenisPerawatan(String jenisPerawatan) { this.jenisPerawatan = jenisPerawatan; }

    public double getBiayaPerbulan() { return biayaPerbulan; }
    public void setBiayaPerbulan(double biayaPerbulan) { this.biayaPerbulan = biayaPerbulan; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis Perawatan: " + jenisPerawatan);
        System.out.println("Biaya Perbulan: " + biayaPerbulan);
    }

    @Override
    public String getJenisNasabah() {
        return "Nasabah Kesehatan";
    }
}

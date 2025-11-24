// Subclass
public class NasabahJiwa extends Nasabah {
    private double uangDilindungi;
    private double biayaPerbulan;

    public NasabahJiwa(String id, String nama, int umur, String jk, String alamat,
                       double uangDilindungi, double biayaPerbulan) {
        super(id, nama, umur, jk, alamat);
        this.uangDilindungi = uangDilindungi;
        this.biayaPerbulan = biayaPerbulan;
    }

    public double getUangDilindungi() { return uangDilindungi; }
    public void setUangDilindungi(double uangDilindungi) { this.uangDilindungi = uangDilindungi; }

    public double getBiayaPerbulan() { return biayaPerbulan; }
    public void setBiayaPerbulan(double biayaPerbulan) { this.biayaPerbulan = biayaPerbulan; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Total Uang Dilindungi: " + uangDilindungi);
        System.out.println("Biaya Perbulan: " + biayaPerbulan);
    }

    @Override
    public String getJenisNasabah() {
        return "Nasabah Jiwa";
    }
}

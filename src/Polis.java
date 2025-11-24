public class Polis {
    private String nomorPolis;
    private String jenisPolis;
    private String status;
    private Nasabah pemilik; //Polis dimiliki 1 Nasabah

    public Polis(String nomorPolis, String jenisPolis, String status, Nasabah pemilik) {
        this.nomorPolis = nomorPolis;
        this.jenisPolis = jenisPolis;
        this.status = status;
        this.pemilik = pemilik;
    }

    public String getNomorPolis() { return nomorPolis; }
    public void setNomorPolis(String nomorPolis) { this.nomorPolis = nomorPolis; }

    public String getJenisPolis() { return jenisPolis; }
    public void setJenisPolis(String jenisPolis) { this.jenisPolis = jenisPolis; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Nasabah getPemilik() { return pemilik; }

    // Method tambahan
    public void tampilkanPolis() {
        System.out.println("Nomor Polis: " + nomorPolis);
        System.out.println("Jenis Polis: " + jenisPolis);
        System.out.println("Status: " + status);
        System.out.println("Pemilik: " + pemilik.getNama());
    }

    public boolean isActive() {
        return status.equalsIgnoreCase("Aktif");
    }
}

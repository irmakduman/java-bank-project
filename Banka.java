public class Banka {
    private String bankaAdi;
    private Adres bankaAdresi;

    public Banka(String bankaAdi, Adres bankaAdresi) {
        this.bankaAdi = bankaAdi;
        this.bankaAdresi = bankaAdresi;
    }

    public String getBankaAdi() {
        return bankaAdi;
    }

    public void setBankaAdi(String bankaAdi) {
        this.bankaAdi = bankaAdi;
    }

    public Adres getBankaAdresi() {
        return bankaAdresi;
    }

    public void setBankaAdresi(Adres bankaAdresi) {
        this.bankaAdresi = bankaAdresi;
    }

    public String toString() {
        return bankaAdi + " - Adres: " + bankaAdresi.toString();
    }
}

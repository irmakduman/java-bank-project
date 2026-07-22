public class BankaHesabi {
    private Banka banka;
    private Kisi sahip;
    private double bakiye;
    private int hesapNumarasi;

    public BankaHesabi(Kisi sahip, Banka banka, double bakiye, int hesapNumarasi) {
        this.sahip = sahip;
        this.banka = banka;
        this.bakiye = bakiye;
        this.hesapNumarasi = hesapNumarasi;
    }

    public double paraCek(double miktar) {
        if (miktar > bakiye) {
            return -1; // Yetersiz bakiye
        }
        bakiye -= miktar;
        return bakiye;
    }

    public double paraYatir(double miktar) {
        bakiye += miktar;
        return bakiye;
    }

    public Banka getBanka() {
        return banka;
    }

    public Kisi getSahip() {
        return sahip;
    }

    public double getBakiye() {
        return bakiye;
    }

    public int getHesapNumarasi() {
        return hesapNumarasi;
    }

    public String toString() {
        return "Hesap No: " + hesapNumarasi + ", Sahip: " + sahip.getAd() + " " + sahip.getSoyad()
                + ", Bakiye: " + bakiye + ", Banka: " + banka.getBankaAdi();
    }
}

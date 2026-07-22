public class Adres {
    private String sokak;
    private String sehir;
    private String postaKodu;
    private String ulke;

    public Adres(String sokak, String sehir, String postaKodu, String ulke) {
        this.sokak = sokak;
        this.sehir = sehir;
        this.postaKodu = postaKodu;
        this.ulke = ulke;
    }

    public String getSokak() {
        return sokak;
    }

    public void setSokak(String sokak) {
        this.sokak = sokak;
    }

    public String getSehir() {
        return sehir;
    }

    public void setSehir(String sehir) {
        this.sehir = sehir;
    }

    public String getPostaKodu() {
        return postaKodu;
    }

    public void setPostaKodu(String postaKodu) {
        this.postaKodu = postaKodu;
    }

    public String getUlke() {
        return ulke;
    }

    public void setUlke(String ulke) {
        this.ulke = ulke;
    }

    public String toString() {
        return sokak + ", " + sehir + ", " + postaKodu + ", " + ulke;
    }
}

import java.util.ArrayList;
import java.util.Scanner;

public class Calistir {
    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);

        ArrayList<Kisi> kisiler = new ArrayList<>();
        ArrayList<Banka> bankalar = new ArrayList<>();
        ArrayList<BankaHesabi> hesaplar = new ArrayList<>();

        while (true) {
            System.out.print("Komut giriniz: ");
            String komutSatiri = giris.nextLine();
            String[] komut = komutSatiri.split(" ");

            if (komut[0].equals("Q")) {
                System.out.println("Program sonlandırıldı.");
                break;
            }

            if (komut[0].equals("kisiOlustur")) {
                String ad = komut[1];
                String soyad = komut[2];
                String dogumTarihi = komut[3];
                String sokak = komut[4];
                String sehir = komut[5];
                String postaKodu = komut[6];
                String ulke = komut[7];

                Adres adres = new Adres(sokak, sehir, postaKodu, ulke);
                Kisi yeniKisi = new Kisi(ad, soyad, dogumTarihi, adres);
                kisiler.add(yeniKisi);
                System.out.println("Kişi oluşturuldu: " + yeniKisi);

            } else if (komut[0].equals("bankaOlustur")) {
                String bankaAdi = komut[1];
                String sokak = komut[2];
                String sehir = komut[3];
                String postaKodu = komut[4];
                String ulke = komut[5];

                Adres adres = new Adres(sokak, sehir, postaKodu, ulke);
                Banka yeniBanka = new Banka(bankaAdi, adres);
                bankalar.add(yeniBanka);
                System.out.println("Banka oluşturuldu: " + yeniBanka);

            } else if (komut[0].equals("bankaHesabiOlustur")) {
                int kisiIndeks = Integer.parseInt(komut[1]);
                int bankaIndeks = Integer.parseInt(komut[2]);
                double bakiye = Double.parseDouble(komut[3]);
                int hesapNumarasi = Integer.parseInt(komut[4]);

                Kisi kisi = kisiler.get(kisiIndeks);
                Banka banka = bankalar.get(bankaIndeks);

                BankaHesabi hesap = new BankaHesabi(kisi, banka, bakiye, hesapNumarasi);
                hesaplar.add(hesap);
                System.out.println("Banka hesabı oluşturuldu: " + hesap);

            } else if (komut[0].equals("paraCek")) {
                int hesapNo = Integer.parseInt(komut[1]);
                double miktar = Double.parseDouble(komut[2]);

                boolean bulundu = false;
                for (BankaHesabi hesap : hesaplar) {
                    if (hesap.getHesapNumarasi() == hesapNo) {
                        double yeniBakiye = hesap.paraCek(miktar);
                        if (yeniBakiye == -1) {
                            System.out.println("Yetersiz bakiye.");
                        } else {
                            System.out.println("Yeni bakiye: " + yeniBakiye);
                        }
                        bulundu = true;
                        break;
                    }
                }
                if (!bulundu) {
                    System.out.println("Hesap bulunamadı.");
                }

            } else if (komut[0].equals("paraYatir")) {
                int hesapNo = Integer.parseInt(komut[1]);
                double miktar = Double.parseDouble(komut[2]);

                boolean bulundu = false;
                for (BankaHesabi hesap : hesaplar) {
                    if (hesap.getHesapNumarasi() == hesapNo) {
                        double yeniBakiye = hesap.paraYatir(miktar);
                        System.out.println("Yeni bakiye: " + yeniBakiye);
                        bulundu = true;
                        break;
                    }
                }
                if (!bulundu) {
                    System.out.println("Hesap bulunamadı.");
                }

            } else {
                System.out.println("Geçersiz komut.");
            }
        }
    }
}

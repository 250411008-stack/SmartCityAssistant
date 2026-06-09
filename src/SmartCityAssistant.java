/* GÜLSÜM KILIÇ
YAZILIM MÜHENDİSLİĞİ
TARİH:2.11.2025
 */


import java.util.Scanner;

public class  SmartCityAssistant{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String doğruPin="4444";
        System.out.println("Lütfen PİN kodunuzu giriniz:");
        String girilenPin = scanner.nextLine();

        if(!girilenPin.equals(doğruPin)){
            System.out.println("HATALI PİN GİRDİNİZ. LÜTFEN TEKRAR DENEYİNİZ");
            girilenPin = scanner.nextLine();

            if(!girilenPin.equals(doğruPin)){
                System.out.println("İKİNCİ KEZ HATALI GİRİŞ YAPTINIZ!!!.PROGRAM SONLANDIRILIYOR");
                System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                return;
            }
        }
        System.out.println("PİN DOĞRULANDI #HOŞ GELDİNİZ#");



        System.out.println("AKILLI ŞEHİR ASİSTANINA HOŞ GELDİNİZ");
        System.out.println("Bir Hizmet Seçin:");
        System.out.println("1. Taksi Ücret Hesaplayıcısı");
        System.out.println("2. Elektrik Faturası Hesaplayıcısı");
        System.out.println("3. Sağlık Kontrolü (BMI ve İdeal Kilo)\n");
        System.out.println("SEÇİMİNİZİ GİRİNİZ (1,2 veya 3):");
        String secim = scanner.nextLine();
        if (!secim.equals("1") && !secim.equals("2") && !secim.equals("3")) {
            System.out.println("Hatalı seçim yaptınız.LÜTFEN 1,2 veya 3 giriniz");
            secim = scanner.nextLine();
            if (!secim.equals("1") && !secim.equals("2") && !secim.equals("3")) {
                System.out.println("İKİNCİ KEZ HATALI GİRİŞ YAPTINIZ .PROGRAM SONLANDIRILIYOR");
                System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                return;
            }
        }

        switch (secim) {

            case "1":
                System.out.println("lütfen adınızı giriniz");
                String ad = scanner.nextLine();
                System.out.println( ad +"  "+"Mesafeyi Giriniz(km): ");
                double mesafe = scanner.nextDouble();
                scanner.nextLine();

                if (mesafe <= 0) {
                    System.out.println("Lütfen pozitif bir değer giriniz!");
                    System.out.println("Mesafeyi Giriniz (km): ");
                    mesafe = scanner.nextDouble();
                    scanner.nextLine();
                    if (mesafe <= 0) {
                        System.out.println("İKİNCİ KEZ HATALI DEĞER GİRDİNİZ.PROGRAM SONLANDIRILIYOR.");
                        System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                        return;
                    }
                }
                double baslangicUcreti = 3.00;
                double gunduzTarifesi = 1.50;
                double geceTarifesi = 2.00;
                double toplamUcret = 0;


                System.out.println("Günün Zamanını Giriniz (day veya night): ");
                String zaman = scanner.nextLine();



                if (zaman.equals("day")) {
                    toplamUcret = baslangicUcreti+mesafe*gunduzTarifesi;
                }else if (zaman.equals("night")) {
                    toplamUcret = baslangicUcreti+geceTarifesi*mesafe;
                }else{
                    System.out.println("HATALI ZAMAN GİRDİNİZ!.LÜTFEN TEKRAR DENEYİN");
                    zaman = scanner.nextLine();
                    if (zaman.equals("day")) {
                        toplamUcret = baslangicUcreti+gunduzTarifesi*mesafe;
                    }else if (zaman.equals("night")) {
                        toplamUcret= baslangicUcreti+geceTarifesi*mesafe;
                    }else{
                        System.out.println("İKİNCİ KEZ HATALI ZAMAN GİRDİNİZ. PROGRAM SONLANDIRILIYOR!!");
                        return;
                    }
                }
                System.out.println("haftasonu olup olmadığını giriniz(yes veya no):");
                String haftasonu = scanner.nextLine();

                switch (haftasonu) {
                    case "yes":
                        toplamUcret += toplamUcret * 0.10;
                        System.out.printf("TOPLAM ÜCRET: " + toplamUcret + "TL"+"\n");
                        System.out.println("TOPLAM ÜCRET BAŞARIYLA HESAPLANDI\n");
                        System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                        break;
                    case "no":
                        System.out.printf("TOPLAM ÜCRET: " + toplamUcret + "TL");
                        System.out.println("Toplam ücret başarıyla hesaplandı!\n");
                        System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                        break;
                    default:
                        System.out.println("Hatalı giriş yaptınız LÜTFEN tekrar deneyiniz");
                        String haftasonu1 = scanner.nextLine();
                        if (haftasonu1.equals("yes")) {
                            toplamUcret+= toplamUcret * 0.10;
                            System.out.println("TOPLAM ÜCRET: " + toplamUcret +"TL");
                            System.out.println("TOPLAM ÜCRET BAŞARIYLA HESAPLANDI\n");
                            System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                        }else if (haftasonu1.equals("no")) {
                            System.out.println("TOPLAM ÜCRET: " + toplamUcret + "TL");
                            System.out.println("TOPLAM ÜCRET BAŞARIYLA HESAPLANDI\n");
                            System.out.println("SMART CİTY SERVİCE ASİSTANI İYİ GÜNLER DİLER");
                        }else
                            System.out.println("İKİNCİ KEZ HATALI GİRİŞ YAPTINIZ PROGRAM SONLANDIRILIYOR!");
                        break;
                }
                break;

            case "2":
                System.out.println("Lütfen adınızı girer misiniz:");
                String ad1 = scanner.nextLine();
                System.out.println(ad1 + " " + "ELEKTİRİK FATURASI HESAPLAYICISINA HOŞ GELDİN\n");
                System.out.println(ad1 + " " + "Tüketilen Birim Sayısını Girer Misin:");
                double birim = scanner.nextDouble();
                scanner.nextLine();
                if (birim <= 0) {
                    System.out.println("Hatalı Giriş Yaptınız Lütfen Pozitif Bir Sayı Giriniz!");
                    birim = scanner.nextDouble();
                    scanner.nextLine();
                    if (birim <= 0) {
                        System.out.println("İKİNCİ KEZ HATALI GİRİŞ YAPTINIZ. PROGRAM SONLANDIRILIYOR!");
                        return;
                    }
                }

                double maliyet;
                if (birim <= 100) {
                    maliyet = birim * 0.50;
                } else if (birim > 100 && birim <= 200) {
                    maliyet = (birim - 100) * 0.75 + 50;
                } else {
                    maliyet = (birim - 200) * 1.20 + 50 + 75;
                }
                double vergi=maliyet/20;
                double toplam=maliyet+vergi;
                if (maliyet> 100) {
                    toplam=maliyet+vergi;
                }

                System.out.println("ELEKTRİK MALİYETİ:"+ maliyet);
                System.out.println("Vergi (%5) :"+ vergi);
                System.out.println("TOPLAM FATURANIZ:" + toplam + "TL");
                return;






            case "3":
                System.out.println("Cinsiyetinizi Giriniz(m veya f)");
                String cinsiyetiniz = scanner.nextLine();
                switch (cinsiyetiniz) {
                    case "m":
                        System.out.println("cinsiyetiniz:erkek");
                        break;
                    case "f":
                        System.out.println("cinsiyetiniz:kadın");
                        break;
                    default:
                        System.out.println("hatalı giriş lütfen 'm' veya 'f' giriniz.");
                        String cinsiyetiniz1 = scanner.nextLine();
                        if (!cinsiyetiniz1.equals("m") && !cinsiyetiniz1.equals("f")) {
                            System.out.println("İKİNCİ KEZ HATALI GİRİŞ YAPTINIZ PROGRAM SONLANDIRILIYOR!");
                            return;
                        }else{
                            cinsiyetiniz = cinsiyetiniz1;

                        }

                }


                //m =erkek f=kadın
                System.out.println("Boyunuzu Giriniz (metre cinsinden): ");
                double boyunuz = scanner.nextDouble();
                scanner.nextLine();
                if (boyunuz <= 0) {
                    System.out.println("Hatalı giriş yaptınız LÜTFEN pozitif bir değer giriniz!");
                    boyunuz = scanner.nextDouble();

                    if (boyunuz <= 0) {
                        System.out.println("İkinci Kez Hatalı Giriş Yaptınız.Program sonlandırılıyor.");
                        return;
                    }
                }

                System.out.println("Kilonuzu Giriniz (kg): ");
                double kilonuz = scanner.nextDouble();
                scanner.nextLine();
                if (kilonuz <= 0) {
                    System.out.println("Hatalı giriş yaptınız LÜTFEN pozitif bir değer giriniz!");
                    kilonuz = scanner.nextDouble();
                    if (kilonuz <= 0) {
                        System.out.println("İkinci Kez Hatalı Giriş Yaptınız program sonlandırılıyor.");
                        return;
                    }
                }
                double BMI = kilonuz / (boyunuz * boyunuz);
                BMI=Math.round(BMI * 100) / 100.0;
                if (BMI <= 18.59) {
                    System.out.println("BMI ' nız=" +BMI + "-zayıf");
                } else if (BMI <= 24.99) {
                    System.out.println("BMI' nız=" + BMI + "-Normal");
                } else if (BMI <= 29.99) {
                    System.out.println("BMI 'nız=" + BMI + "-Fazla Kilolu");
                } else {
                    System.out.println("BMI 'nız =" + BMI + "-Obez");
                }

                //ideal kilo tahmini

                if(cinsiyetiniz.equals("m")){
                    double idealKilo=22*boyunuz*boyunuz;
                    idealKilo=Math.ceil(idealKilo * 10) / 10.0;
                    System.out.println("İDEAL KİLONUZ=" + idealKilo+"kg");
                }else {
                    double idealKilo = 21 * boyunuz * boyunuz;
                    idealKilo=Math.ceil(idealKilo * 10) /10.0;
                    System.out.println("İDEAL KİLONUZ=" + idealKilo + "kg");
                }
                break;
            default:
                System.out.println("Hatalı giriş yaptınız. lütfen 1,2 veya 3 değerlerinden birini giriniz ");
                String giriniz = scanner.nextLine();
                scanner.nextLine();
                break;



        }
    }
}


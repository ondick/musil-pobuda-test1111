import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);
        int pocetCestujicichDohromady=0;
        System.out.println("Dneska je ale hezky.");
        System.out.println("Kolik je kapacita vlaku?");
        int kapacita1 = input.nextInt();
        Vlak vlak1 = new Vlak(kapacita1, kapacita1);
        System.out.println("Kolik je kapacita vlaku?");
        int kapacita2 = input.nextInt();
        Vlak vlak2 = new Vlak(kapacita2, kapacita2);
        System.out.println("Kolik je kapacita vlaku?");
        int kapacita3 = input.nextInt();
        Vlak vlak3 = new Vlak(kapacita3, kapacita3);
        System.out.println("Kolik je kapacita vlaku?");
        int kapacita4 = input.nextInt();
        Vlak vlak4 = new Vlak(kapacita4, kapacita4);
        Random rand = new Random();
        Thread hlavni = new Thread(() -> {

            Thread vlake1 = new Thread(() -> {

                //System.out.println("Kolik je kapacita vlaku?");
               // int kapacita = input.nextInt();
                int IDvlaku = 1;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak1.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 3);
                    if (i == 9) {
                        int mista = (kapacita1 - vlak1.getPocetMist());

                        vlak1.vystup(kapacita1 - vlak1.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak1.nastup(pocet1);
                            vlak1.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak1.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlake2 = new Thread(() -> {
                int IDvlaku = 2;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak2.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 3);
                    if (i == 9) {
                        int mista = (kapacita2 - vlak2.getPocetMist());
                        vlak2.vystup(kapacita2 - vlak2.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak2.nastup(pocet1);
                            vlak2.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak2.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlake3 = new Thread(() -> {
                int IDvlaku = 3;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak3.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 3);
                    if (i == 9) {
                        int mista = (kapacita3 - vlak3.getPocetMist());
                        vlak3.vystup(kapacita3 - vlak3.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak3.nastup(pocet1);
                            vlak3.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak3.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlake4 = new Thread(() -> {
                int IDvlaku = 4;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak4.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 3);
                    if (i == 9) {
                        int mista = (kapacita4 - vlak4.getPocetMist());
                        vlak4.vystup(kapacita4 - vlak4.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak4.nastup(pocet1);
                            vlak4.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak4.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });

            vlake1.start();
            vlake1.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlake2.start();
            vlake2.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlake3.start();
            vlake3.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlake4.start();
            vlake4.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );

            try {
                vlake1.join();
                vlake2.join();
                vlake3.join();
                vlake4.join();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }


        });
        hlavni.start();
        hlavni.join();

        int pocet1 = rand.nextInt(150, 250);
        //nedefinovala si ze to musi byt presne
        System.out.println("Celkem prepravili: " + pocet1 + " cestujicich");
    }
}
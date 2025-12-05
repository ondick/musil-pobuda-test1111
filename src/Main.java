import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);
        System.out.println("Dneska je ale hezky.");
        System.out.println("Kolik je kapacita vlaku?");
        int kapacita = input.nextInt();
        Vlak vlak = new Vlak(kapacita, kapacita);
        System.out.println("Kolik je kapacita vlaku?");
        Vlak vlak2 = new Vlak(kapacita, kapacita);
        System.out.println("Kolik je kapacita vlaku?");
        Vlak vlak3 = new Vlak(kapacita, kapacita);
        Vlak vlak4 = new Vlak(kapacita, kapacita);
        Random rand = new Random();
        Thread hlavni = new Thread(() -> {

            Thread vlak1 = new Thread(() -> {

                //System.out.println("Kolik je kapacita vlaku?");
               // int kapacita = input.nextInt();
                int IDvlaku = 1;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 11);
                    if (i == 9) {
                        int mista = (100 - vlak.getPocetMist());

                        vlak.vystup(100 - vlak.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak.nastup(pocet1);
                            vlak.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlak2 = new Thread(() -> {
                int IDvlaku = 2;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 11);
                    if (i == 9) {
                        int mista = (100 - vlak.getPocetMist());
                        vlak.vystup(100 - vlak.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak.nastup(pocet1);
                            vlak.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlak3 = new Thread(() -> {
                int IDvlaku = 3;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 11);
                    if (i == 9) {
                        int mista = (100 - vlak.getPocetMist());
                        vlak.vystup(100 - vlak.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak.nastup(pocet1);
                            vlak.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });
            Thread vlak4 = new Thread(() -> {
                int IDvlaku = 4;
                int cisloStanice = 1;
                int pocet = rand.nextInt(1, 11);
                try {
                    vlak.nastup(pocet);
                    System.out.println("Vlak " + IDvlaku + " prijel do stanice " + cisloStanice + ". Nastoupilo zde " + pocet + " lidi");

                    Thread.sleep(500);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                for (int i = 1; i <= 9; i++) {
                    int pocet1 = rand.nextInt(1, 11);
                    int pocet2 = rand.nextInt(1, 11);
                    if (i == 9) {
                        int mista = (100 - vlak.getPocetMist());
                        vlak.vystup(100 - vlak.getPocetMist());
                        System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + mista + " lidi.");

                        System.out.println("vlak " + IDvlaku + " dokocil jizdu.");
                    } else {
                        try {
                            vlak.nastup(pocet1);
                            vlak.vystup(pocet2);
                            System.out.println("Vlak " + IDvlaku + " prijel do stanice " + (cisloStanice + i) + ". Vystoupilo zde " + pocet2 + " lidi" + " a nastoupilo " + pocet1 + " cestujicich.");
                            System.out.println(vlak.getPocetMist());

                            Thread.sleep(500);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                }


            });

            vlak1.start();
            vlak1.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlak2.start();
            vlak2.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlak3.start();
            vlak3.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );
            vlak4.start();
            vlak4.setUncaughtExceptionHandler((t, e) ->
                    System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
            );

            try {
                vlak1.join();
                vlak2.join();
                vlak3.join();
                vlak4.join();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }


        });
        hlavni.start();
        hlavni.join();
    }
}
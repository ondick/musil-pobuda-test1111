public class Vlak implements Runnable {
    private int pocetMist;
    private final int kapacita;

    public Vlak(int kapacita, int pocetMist) {
        this.kapacita = kapacita;
        this.pocetMist = pocetMist;
    }

    public synchronized void nastup(int pocet){
        if (pocetMist >=pocet) {
            pocetMist -= pocet;
        }
        else  {
            throw new IllegalArgumentException();
            //System.out.println("nastoupilo: "+pocet+" lidi, volných míst zbývá: "+pocetMist);
        }
    }
    public synchronized void vystup(int pocet){
        if ((pocetMist + pocet)>kapacita){

            throw new IllegalArgumentException();
        }
        else{
            pocetMist += pocet;
            //System.out.println("vystoupilo "+pocet+" lidi, volých míst je nyní "+pocetMist);

        }
    }

    public int getPocetMist() {
        return pocetMist;
    }

    public int getKapacita() {
        return kapacita;
    }

    @Override
    public void run() {

    }


}

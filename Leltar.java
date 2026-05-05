public class Leltar {
    private String menevezes;
    private int beszerzEv;
    private int darab;
    private int egysegar;

    public Leltar(String line){
        String[] tomb = line.split(";");
        menevezes = tomb[0];
        beszerzEv = Integer.parseInt(tomb[1]);
        darab = Integer.parseInt(tomb[2]);
        egysegar = Integer.parseInt(tomb[3]);
    }

    public String getMenevezes() {
        return menevezes;
    }

    public int getBeszerzEv() {
        return beszerzEv;
    }

    public int getDarab() {
        return darab;
    }

    public int getEgysegar() {
        return egysegar;
    }

    @Override
    public String toString() {
        return String.format("%d x %s = %d,-Ft",darab,menevezes,darab*egysegar);
    }
}


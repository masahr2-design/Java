public class Main {

    public static void main(String[] args) {

        PivskaSteklenica p = new PivskaSteklenica("rjava", 0.5, "Laško", 5, 4.5);

        p.izpisiPodatke();

        System.out.println("Stopnja alkohola: " + p.getStopnjaAlkohola() + " %");
    }
}
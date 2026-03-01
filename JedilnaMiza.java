/**
 * Razred JedilnaMiza
 * @author Maša Hrovatič
 * @version Vaja 28
 */
public class JedilnaMiza extends Miza {

    int steviloSedezev;

    public JedilnaMiza(String material, int steviloNog, boolean zasedena, int steviloSedezev) {
        super(material, steviloNog, zasedena);
        this.steviloSedezev = steviloSedezev;
    }

    public void preveriProstor(int gostje) {
        if (gostje <= steviloSedezev) {
            System.out.println("Miza ima dovolj prostora za goste.");
        } else {
            System.out.println("Premalo sedežev!");
        }
    }
}
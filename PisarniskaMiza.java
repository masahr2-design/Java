/**
 * Razred PisarniškaMiza
 * @author Maša Hrovatič
 * @version Vaja 28
 */
public class PisarniškaMiza extends Miza {

    boolean imaPredale;

    public PisarniškaMiza(String material, int steviloNog, boolean zasedena, boolean imaPredale) {
        super(material, steviloNog, zasedena);
        this.imaPredale = imaPredale;
    }

    public void preveriShranjevanje() {
        if (imaPredale) {
            System.out.println("Miza omogoča shranjevanje dokumentov.");
        } else {
            System.out.println("Miza nima predalov.");
        }
    }
}
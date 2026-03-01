public class PivskaSteklenica extends Steklenica implements AlkoholnaPijaca {

    private String znamka;
    private double temperatura;
    private double alkohol;

    public PivskaSteklenica(String barva, double volumen, String znamka,
                          double temperatura, double alkohol) {
        super(barva, volumen);

        if (znamka == null || znamka.trim().isEmpty()) {
            throw new IllegalArgumentException("Znamka ne sme biti prazna.");
        }
        if (temperatura < -10 || temperatura > 30) {
            throw new IllegalArgumentException("Temperatura ni smiselna.");
        }
        if (alkohol < 0 || alkohol > 100) {
            throw new IllegalArgumentException("Stopnja alkohola mora biti med 0 in 100.");
        }

        this.znamka = znamka;
        this.temperatura = temperatura;
        this.alkohol = alkohol;
    }

    @Override
    public double getStopnjaAlkohola() {
        return alkohol;
    }

    public String getZnamka() {
        return znamka;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setZnamka(String znamka) {
        if (znamka == null || znamka.trim().isEmpty()) {
            throw new IllegalArgumentException("Znamka ne sme biti prazna.");
        }
        this.znamka = znamka;
    }

    public void setTemperatura(double temperatura) {
        if (temperatura < -10 || temperatura > 30) {
            throw new IllegalArgumentException("Temperatura ni smiselna.");
        }
        this.temperatura = temperatura;
    }

    public void setAlkohol(double alkohol) {
        if (alkohol < 0 || alkohol > 100) {
            throw new IllegalArgumentException("Stopnja alkohola mora biti med 0 in 100.");
        }
        this.alkohol = alkohol;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + znamka + " | " + alkohol + " %";
    }
}
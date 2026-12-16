public class Telepules {

    private int id;
    private int irszam;
    private String telepules_nev;
    private String part;
    private String leiras;

    public Telepules(int id, int irszam, String telepules_nev, String part, String leiras) {
        this.id = id;
        this.irszam = irszam;
        this.telepules_nev = telepules_nev;
        this.part = part;
        this.leiras = leiras;
    }

    public Telepules(int id, int irszam, String telepules_nev, String part) {
        this.id = id;
        this.irszam = irszam;
        this.telepules_nev = telepules_nev;
        this.part = part;
    }

    public int getId() {
        return id;
    }

    public int getIrszam() {
        return irszam;
    }

    public String getTelepules_nev() {
        return telepules_nev;
    }

    public String getPart() {
        return part;
    }

    public String getLeiras() {
        return leiras;
    }

    public void setLeiras(String leiras) {
        this.leiras = leiras;
    }
}

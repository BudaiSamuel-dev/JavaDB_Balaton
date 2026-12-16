public class Latnivalo {

    private int id;
    private int telepules_id;
    private String megnevezes;
    private Integer belepo;

    public Latnivalo(int id, int telepules_id, String megnevezes, Integer belepo) {
        this.id = id;
        this.telepules_id = telepules_id;
        this.megnevezes = megnevezes;
        this.belepo = belepo;
    }

    public Latnivalo(int id, int telepules_id, String megnevezes) {
        this.id = id;
        this.telepules_id = telepules_id;
        this.megnevezes = megnevezes;
    }

    public int getId() {
        return id;
    }

    public int getTelepules_id() {
        return telepules_id;
    }

    public String getMegnevezes() {
        return megnevezes;
    }

    public Integer getBelepo() {
        return belepo;
    }

    public void setBelepo(Integer belepo) {
        this.belepo = belepo;
    }
}

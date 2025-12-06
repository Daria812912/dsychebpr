public class Tovar {
    private int idTovar;
    private String naimenovanie;
    private String artikul;
    private String opisanie;
    private String edinicaIzmereniya;
    
    public Tovar(int idTovar, String naimenovanie, String artikul, 
                String opisanie, String edinicaIzmereniya) {
        this.idTovar = idTovar;
        this.naimenovanie = naimenovanie;
        this.artikul = artikul;
        this.opisanie = opisanie;
        this.edinicaIzmereniya = edinicaIzmereniya;
    }
    
    public int getIdTovar() { return idTovar; }
    public String getNaimenovanie() { return naimenovanie; }
    public String getArtikul() { return artikul; }
    public String getOpisanie() { return opisanie; }
    public String getEdinicaIzmereniya() { return edinicaIzmereniya; }
}

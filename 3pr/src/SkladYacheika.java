public class SkladYacheika {
    private int idYacheiki;
    private String kodYacheiki;
    private String zonaHraneniya;
    private String tipYacheiki;
    
    public SkladYacheika(int idYacheiki, String kodYacheiki, 
                        String zonaHraneniya, String tipYacheiki) {
        this.idYacheiki = idYacheiki;
        this.kodYacheiki = kodYacheiki;
        this.zonaHraneniya = zonaHraneniya;
        this.tipYacheiki = tipYacheiki;
    }
    
    public int getIdYacheiki() { return idYacheiki; }
    public String getKodYacheiki() { return kodYacheiki; }
    public String getZonaHraneniya() { return zonaHraneniya; }
    public String getTipYacheiki() { return tipYacheiki; }
}

public class TipOperacii {
    private int idOperacii;
    private int idTovar;
    private int idYacheiki;
    private int kolichestvo;
    private boolean prihod;
    private boolean rashod;
    private String naimenovanieTovar;
    private String kodYacheiki;
    
    public TipOperacii(int idOperacii, int idTovar, int idYacheiki, 
                      int kolichestvo, boolean prihod, boolean rashod) {
        this.idOperacii = idOperacii;
        this.idTovar = idTovar;
        this.idYacheiki = idYacheiki;
        this.kolichestvo = kolichestvo;
        this.prihod = prihod;
        this.rashod = rashod;
    }
    
    public int getIdOperacii() { return idOperacii; }
    public int getIdTovar() { return idTovar; }
    public int getIdYacheiki() { return idYacheiki; }
    public int getKolichestvo() { return kolichestvo; }
    public boolean isPrihod() { return prihod; }
    public boolean isRashod() { return rashod; }
    public String getNaimenovanieTovar() { return naimenovanieTovar; }
    public String getKodYacheiki() { return kodYacheiki; }
    
    public void setNaimenovanieTovar(String naimenovanieTovar) { 
        this.naimenovanieTovar = naimenovanieTovar; 
    }
    public void setKodYacheiki(String kodYacheiki) { 
        this.kodYacheiki = kodYacheiki; 
    }
}

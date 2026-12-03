package techstore;

public class Peripheriques extends Article {
    private String technologieDeConnexion;
    private String interfaceAvecOrdinateur;

    public Peripheriques(String nom, double prix, String technologieDeConnexion,
                         String interfaceAvecOrdinateur) {
        super(nom, prix);
        this.technologieDeConnexion = technologieDeConnexion;
        this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
    }

    public String getTechnologieDeConnexion() { return technologieDeConnexion; }
    public void setTechnologieDeConnexion(String t) { this.technologieDeConnexion = t; }
    public String getInterfaceAvecOrdinateur() { return interfaceAvecOrdinateur; }
    public void setInterfaceAvecOrdinateur(String i) { this.interfaceAvecOrdinateur = i; }

    @Override
    public String toString() {
        return super.toString() + ", technologieDeConnexion=" + technologieDeConnexion
                + ", interfaceAvecOrdinateur=" + interfaceAvecOrdinateur;
    }
}

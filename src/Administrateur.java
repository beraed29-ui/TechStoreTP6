package techstore;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(String cin, String nom, String prenom, Adresse adresse) {
        this(cin, nom, prenom, adresse, new Stock());
    }

    public Administrateur(String cin, String nom, String prenom, Adresse adresse, Stock stock) {
        super(cin, nom, prenom, adresse);
        this.stock = stock;
    }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    public void ajouterArticle(Article article, long quantite) {
        stock.ajouterArticle(article, quantite);
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        stock.ajouterArticle(nom, prix, quantite);
    }

    public void ajouterArticle(String nom, double prix, int capacite, long quantite) {
        ajouterArticle(new ComposantStockage(nom, prix, capacite), quantite);
    }

    public void ajouterArticle(String nom, double prix, String technologieDeConnexion,
                               String interfaceAvecOrdinateur, long quantite) {
        ajouterArticle(new Peripheriques(nom, prix, technologieDeConnexion,
                interfaceAvecOrdinateur), quantite);
    }

    public void ajouterArticle(String nom, double prix, double resolutionEcran, String processeur,
                               long ram, SystemeExploitation os, double photoArriere,
                               double photoFrontal, int nbSim, long capaciteBatterie,
                               long quantite) {
        ajouterArticle(new Mobile(nom, prix, resolutionEcran, processeur, ram, os,
                photoArriere, photoFrontal, nbSim, capaciteBatterie), quantite);
    }

    public void ajouterArticle(String nom, double prix, double resolutionEcran, String processeur,
                               long ram, SystemeExploitation os, long disqueDur,
                               String carteGraphique, String alimentation, long quantite) {
        ajouterArticle(new OrdinateurDeBureau(nom, prix, resolutionEcran, processeur, ram, os,
                disqueDur, carteGraphique, alimentation), quantite);
    }

    public void ajouterArticle(String nom, double prix, double resolutionEcran, String processeur,
                               long ram, SystemeExploitation os, long disqueDur,
                               String carteGraphique, long capaciteBatterie, long quantite) {
        ajouterArticle(new OrdinateurPortable(nom, prix, resolutionEcran, processeur, ram, os,
                disqueDur, carteGraphique, capaciteBatterie), quantite);
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        return stock.modifierArticle(reference, nom, prix, quantite);
    }

    public boolean supprimerArticle(String reference) {
        return stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur [" + super.toString() + "]\nStock :\n" + stock;
    }
}

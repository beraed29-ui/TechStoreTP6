package techstore;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private static int idFacture = 0;
    private static final String DOSSIER_FACTURES = "factures";

    private ArrayList<Element> panier;

    public Client(String cin, String nom, String prenom, Adresse adresse, ArrayList<Element> panier) {
        super(cin, nom, prenom, adresse);
        this.panier = panier;
    }

    public Client(String cin, String nom, String prenom, Adresse adresse) {
        this(cin, nom, prenom, adresse, new ArrayList<Element>());
    }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String reference) {
        for (Element e : panier)
            if (e.equals(reference))
                return e;
        return null;
    }

    public boolean ajouterAuPanier(Stock stock, String reference, long quantite) {
        Element enStock = stock.trouverArticle(reference);
        if (enStock == null)
            return false;
        if (quantite <= 0)
            throw new IllegalArgumentException("La quantité doit être strictement positive.");

        Element dansPanier = trouverArticle(reference);
        long dejaDansPanier = (dansPanier == null) ? 0 : dansPanier.getQuantite();
        if (dejaDansPanier + quantite > enStock.getQuantite())
            throw new IllegalArgumentException("Quantité insuffisante en stock : disponible = "
                    + enStock.getQuantite() + ", déjà dans votre panier = " + dejaDansPanier + ".");

        if (dansPanier != null)
            dansPanier.incrementerQuantite(quantite);
        else
            panier.add(new Element(enStock.getArticle(), quantite));
        return true;
    }

    public boolean mettreAjourQuantite(String reference, long nouvelleQuantite) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        if (nouvelleQuantite <= 0)
            throw new IllegalArgumentException(
                    "La quantité doit être strictement positive (utilisez la suppression pour retirer l'article).");
        e.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        panier.remove(e);
        return true;
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        String s = "Client [" + super.toString() + "]\nPanier :\n";
        if (panier.isEmpty())
            return s + "(vide)\n";
        for (Element e : panier)
            s += e + "\n";
        return s;
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public double finaliserCommande(Stock stock) {
        if (panier.isEmpty())
            throw new IllegalArgumentException("Votre panier est vide.");

        for (Element e : panier) {
            Element enStock = stock.trouverArticle(e.getReferenceArticle());
            if (enStock == null)
                throw new IllegalArgumentException("L'article " + e.getNomArticle()
                        + " n'est plus disponible en stock.");
            if (enStock.getQuantite() < e.getQuantite())
                throw new IllegalArgumentException("Stock insuffisant pour " + e.getNomArticle()
                        + " : disponible = " + enStock.getQuantite() + ".");
        }

        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " TND");

        for (Element e : panier) {
            String ref = e.getReferenceArticle();
            stock.decrementerQuantiteArticle(ref, e.getQuantite());
            if (stock.trouverArticle(ref).getQuantite() == 0)
                stock.supprimerArticle(ref);
        }

        panier.clear();
        return total;
    }

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";

        File dossier = new File(DOSSIER_FACTURES);
        dossier.mkdirs();
        File fichier;
        do {
            idFacture++;
            fichier = new File(dossier, "Facture_" + idFacture + ".txt");
        } while (fichier.exists());

        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                    + "\t\t\t" + e.getQuantite()
                    + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n"
                + "\t\tTotal:\t" + total;

        try (BufferedWriter br = new BufferedWriter(new FileWriter(fichier))) {
            br.write(facture + "\n\n");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        System.out.println("Facture générée : " + fichier.getPath());
        return total;
    }
}

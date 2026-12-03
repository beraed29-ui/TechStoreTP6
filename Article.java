package techstore;

public class Article {
    private static int compteur = 0;

    private int id;
    private String nom;
    private String reference;
    private double prix;

    public Article(String nom, double prix) {
        if (nom == null || nom.trim().isEmpty())
            throw new IllegalArgumentException("Le nom de l'article ne peut pas être vide.");
        if (prix < 0)
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
        this.id = ++compteur;
        this.nom = nom;
        this.prix = prix;
        genererReference();
    }

    private void genererReference() {
        String sansEspaces = nom.replace(" ", "");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sansEspaces.length(); i += 5)
            sb.append(sansEspaces.charAt(i));
        this.reference = sb.toString() + id;
    }

    public int getId() { return id; }
    public String getReference() { return reference; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }

    public void setReference(String reference) { this.reference = reference; }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty())
            throw new IllegalArgumentException("Le nom de l'article ne peut pas être vide.");
        this.nom = nom;
        genererReference();
    }

    public void setPrix(double prix) {
        if (prix < 0)
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
        this.prix = prix;
    }

    public void modifier(String nom) {
        setNom(nom);
    }

    public void modifier(String nom, double prix) {
        setPrix(prix);
        setNom(nom);
    }

    @Override
    public String toString() {
        return "id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix;
    }
}

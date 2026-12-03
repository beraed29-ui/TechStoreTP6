package techstore;

public class Element {
    private Article article;
    private long quantite;

    public Element(Article article, long quantite) {
        setArticle(article);
        setQuantite(quantite);
    }

    public Element(String nom, double prix, long quantite) {
        this(new Article(nom, prix), quantite);
    }

    public Article getArticle() { return article; }
    public long getQuantite() { return quantite; }
    public String getReferenceArticle() { return article.getReference(); }
    public String getNomArticle() { return article.getNom(); }
    public double getPrixArticle() { return article.getPrix(); }

    public void setArticle(Article article) {
        if (article == null)
            throw new IllegalArgumentException("L'article ne peut pas être null.");
        this.article = article;
    }

    public void setQuantite(long quantite) {
        if (quantite < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative.");
        this.quantite = quantite;
    }

    public void incrementerQuantite(long q) {
        if (q <= 0)
            throw new IllegalArgumentException("La quantité à ajouter doit être strictement positive.");
        this.quantite += q;
    }

    public void decrementerQuantite(long q) {
        if (q <= 0)
            throw new IllegalArgumentException("La quantité à retirer doit être strictement positive.");
        if (q > quantite)
            throw new IllegalArgumentException("Quantité insuffisante : disponible = " + quantite + ".");
        this.quantite -= q;
    }

    public void modifier(String nom, double prix, long quantite) {
        if (quantite < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative.");
        article.modifier(nom, prix);
        this.quantite = quantite;
    }

    public boolean equals(String reference) {
        return article.getReference().equals(reference);
    }

    public boolean equals(Article autre) {
        return autre != null && article.getId() == autre.getId();
    }

    @Override
    public String toString() {
        return "Element [article=" + article + ", quantite=" + quantite + "]";
    }
}

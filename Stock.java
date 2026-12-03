package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        this.articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public Stock(ArrayList<String> noms, ArrayList<Double> prix, ArrayList<Long> quantites) {
        this();
        if (noms.size() != prix.size() || noms.size() != quantites.size())
            throw new IllegalArgumentException("Les trois listes doivent avoir la même taille.");
        for (int i = 0; i < noms.size(); i++)
            ajouterArticle(noms.get(i), prix.get(i), quantites.get(i));
    }

    public ArrayList<Element> getArticleList() { return articleList; }

    public int getArticleNb() { return articleList.size(); }

    public void setArticleList(ArrayList<Element> articleList) { this.articleList = articleList; }

    public void ajouterArticle(Article article, long quantite) {
        if (quantite <= 0)
            throw new IllegalArgumentException("La quantité doit être strictement positive.");
        Element existant = trouverArticle(article.getReference());
        if (existant != null)
            existant.incrementerQuantite(quantite);
        else
            articleList.add(new Element(article, quantite));
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        ajouterArticle(new Article(nom, prix), quantite);
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList)
            if (e.equals(reference))
                return e;
        return null;
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        e.modifier(nom, prix, quantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        articleList.remove(e);
        return true;
    }

    public boolean incrementerQuantiteArticle(String reference, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        e.incrementerQuantite(quantite);
        return true;
    }

    public boolean decrementerQuantiteArticle(String reference, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null)
            return false;
        e.decrementerQuantite(quantite);
        return true;
    }

    @Override
    public String toString() {
        if (articleList.isEmpty())
            return "Le stock est vide.\n";
        String s = "";
        for (Element e : articleList)
            s += e.toString() + "\n";
        return s;
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++)
            articleTable[i] = articleList.get(i);
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }
}

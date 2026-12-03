package techstore;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int lireEntier(String message) {
        while (true) {
            try {
                return Integer.parseInt(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide : entrez un nombre entier.");
            }
        }
    }

    private static long lireLong(String message) {
        while (true) {
            try {
                return Long.parseLong(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide : entrez un nombre entier.");
            }
        }
    }

    private static double lireDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide : entrez un nombre.");
            }
        }
    }

    private static SystemeExploitation lireSysteme() {
        SystemeExploitation[] valeurs = SystemeExploitation.values();
        System.out.println("Système d'exploitation :");
        for (int i = 0; i < valeurs.length; i++)
            System.out.println("  " + i + " - " + valeurs[i]);
        while (true) {
            int c = lireEntier("Votre choix : ");
            if (c >= 0 && c < valeurs.length)
                return valeurs[c];
            System.out.println("Choix invalide.");
        }
    }

    private static void ajouterArticleGerant(Administrateur gerant) {
        System.out.println("Catégorie : 0 Article simple | 1 Mobile | 2 PC de bureau | "
                + "3 PC portable | 4 Composant de stockage | 5 Périphérique");
        int cat = lireEntier("Votre choix : ");
        if (cat < 0 || cat > 5) {
            System.out.println("Catégorie invalide.");
            return;
        }
        String nom = lireTexte("Nom : ");
        double prix = lireDouble("Prix (TND) : ");

        if (cat == 0) {
            long q = lireLong("Quantité : ");
            gerant.ajouterArticle(nom, prix, q);
        } else if (cat == 4) {
            int capacite = lireEntier("Capacité (Go) : ");
            long q = lireLong("Quantité : ");
            gerant.ajouterArticle(nom, prix, capacite, q);
        } else if (cat == 5) {
            String tech = lireTexte("Technologie de connexion (USB, Bluetooth, Wi-Fi) : ");
            String itf = lireTexte("Interface avec l'ordinateur (USB-A, USB-C, sans fil) : ");
            long q = lireLong("Quantité : ");
            gerant.ajouterArticle(nom, prix, tech, itf, q);
        } else {
            double res = lireDouble("Résolution de l'écran : ");
            String proc = lireTexte("Processeur : ");
            long ram = lireLong("RAM (Go) : ");
            SystemeExploitation os = lireSysteme();
            if (cat == 1) {
                double ar = lireDouble("Appareil photo arrière (Mpx) : ");
                double av = lireDouble("Appareil photo frontal (Mpx) : ");
                int sim = lireEntier("Nombre de SIM : ");
                long bat = lireLong("Capacité batterie (mAh) : ");
                long q = lireLong("Quantité : ");
                gerant.ajouterArticle(nom, prix, res, proc, ram, os, ar, av, sim, bat, q);
            } else {
                long disque = lireLong("Disque dur (Go) : ");
                String carte = lireTexte("Carte graphique : ");
                if (cat == 2) {
                    String alim = lireTexte("Alimentation : ");
                    long q = lireLong("Quantité : ");
                    gerant.ajouterArticle(nom, prix, res, proc, ram, os, disque, carte, alim, q);
                } else {
                    long bat = lireLong("Capacité batterie (mAh) : ");
                    long q = lireLong("Quantité : ");
                    gerant.ajouterArticle(nom, prix, res, proc, ram, os, disque, carte, bat, q);
                }
            }
        }
        System.out.println("Article ajouté avec succès.");
    }

    private static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n========== GESTION DU STOCK TECHSTORE ==========");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité d'un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                case 0:
                    ajouterArticleGerant(gerant);
                    break;
                case 1: {
                    String ref = lireTexte("Référence de l'article : ");
                    long q = lireLong("Quantité à ajouter : ");
                    if (gerant.getStock().incrementerQuantiteArticle(ref, q))
                        System.out.println("Quantité augmentée avec succès.");
                    else
                        System.out.println("Article introuvable : " + ref);
                    break;
                }
                case 2: {
                    String ref = lireTexte("Référence de l'article à modifier : ");
                    if (gerant.getStock().trouverArticle(ref) == null) {
                        System.out.println("Article introuvable : " + ref);
                        break;
                    }
                    String nom = lireTexte("Nouveau nom : ");
                    double prix = lireDouble("Nouveau prix (TND) : ");
                    long q = lireLong("Nouvelle quantité : ");
                    gerant.modifierArticle(ref, nom, prix, q);
                    System.out.println("Article modifié avec succès (la référence a été recalculée).");
                    break;
                }
                case 3: {
                    String ref = lireTexte("Référence de l'article à supprimer : ");
                    if (gerant.supprimerArticle(ref))
                        System.out.println("Article supprimé avec succès.");
                    else
                        System.out.println("Article introuvable : " + ref);
                    break;
                }
                case 4:
                    System.out.println("----- Stock (" + gerant.getStock().getArticleNb() + " articles) -----");
                    gerant.afficherStock();
                    break;
                case 5:
                    System.out.println("Retour au menu principal.");
                    break;
                default:
                    System.out.println("Choix invalide.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        } while (choix != 5);
    }

    private static void menuClient(Client client, Stock stock) {
        System.out.println("Bonjour cher/chère client(e) " + client.getPrenom() + " " + client.getNom());
        int choix;
        do {
            System.out.println("\n========== ESPACE CLIENT TECHSTORE ==========");
            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                case 0: {
                    String ref = lireTexte("Référence de l'article : ");
                    long q = lireLong("Quantité souhaitée : ");
                    if (client.ajouterAuPanier(stock, ref, q))
                        System.out.println("Article ajouté au panier.");
                    else
                        System.out.println("Article introuvable en stock : " + ref);
                    break;
                }
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2: {
                    int ordre = lireEntier("Affichage : 0 normal | 1 prix croissant | 2 prix décroissant : ");
                    if (ordre == 1)
                        client.afficherStockCroissant(stock);
                    else if (ordre == 2)
                        client.afficherStockDecroissant(stock);
                    else
                        System.out.println(stock);
                    break;
                }
                case 3: {
                    String ref = lireTexte("Référence de l'article du panier : ");
                    long q = lireLong("Nouvelle quantité : ");
                    if (client.mettreAjourQuantite(ref, q))
                        System.out.println("Quantité mise à jour.");
                    else
                        System.out.println("Cet article n'est pas dans votre panier : " + ref);
                    break;
                }
                case 4: {
                    String ref = lireTexte("Référence de l'article à retirer : ");
                    if (client.supprimerArticle(ref))
                        System.out.println("Article retiré du panier.");
                    else
                        System.out.println("Cet article n'est pas dans votre panier : " + ref);
                    break;
                }
                case 5:
                    client.finaliserCommande(stock);
                    System.out.println("Commande finalisée. Merci pour votre achat !");
                    break;
                case 6:
                    client.annulerCommande();
                    System.out.println("Commande annulée : le panier est vide.");
                    break;
                case 7:
                    System.out.println("Retour au menu principal.");
                    break;
                default:
                    System.out.println("Choix invalide.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        } while (choix != 7);
    }

    public static void main(String[] args) {
        ArrayList<String> noms = new ArrayList<String>();
        ArrayList<Double> prix = new ArrayList<Double>();
        ArrayList<Long> quantites = new ArrayList<Long>();
        noms.add("Micro Casque 588 Filaire");   prix.add(49.9);   quantites.add(15L);
        noms.add("Clavier Logitech K120");      prix.add(35.0);   quantites.add(20L);
        noms.add("Souris Sans Fil HP");         prix.add(29.5);   quantites.add(30L);

        Stock stock = new Stock(noms, prix, quantites);

        Administrateur gerant = new Administrateur("01111111", "Kbayer", "Jasser",
                new Adresse("Jendouba", 8160), stock);
        Client client = new Client("02222222", "Smida", "Ghayth", new Adresse("Monastir", 5000));

        gerant.ajouterArticle("Samsung Galaxy A54", 1199.0, 6.4, "Exynos 1380", 8,
                SystemeExploitation.Android, 50, 32, 2, 5000, 10);
        gerant.ajouterArticle("Lenovo ThinkPad E14", 2399.0, 14.0, "Intel Core i5", 16,
                SystemeExploitation.Windows, 512, "Intel Iris Xe", 4500, 5);
        gerant.ajouterArticle("SSD Kingston 1To", 189.0, 1000, 12);
        gerant.ajouterArticle("Clé USB SanDisk 64Go", 24.0, 64, 40);

        int choix;
        do {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            choix = lireEntier("Votre choix : ");
            switch (choix) {
            case 0:
                menuGerant(gerant);
                break;
            case 1:
                menuClient(client, gerant.getStock());
                break;
            case 2:
                System.out.println("Au revoir !");
                break;
            default:
                System.out.println("Choix invalide.");
            }
        } while (choix != 2);
    }
}

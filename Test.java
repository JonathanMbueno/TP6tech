package Techstore2;
import java.util.Scanner;

public class Test {

	    static String lireTexte(Scanner sc, String message) {
	        System.out.print(message);
	        return sc.nextLine().trim();
	    }

	    static int lireInt(Scanner sc, String message) {
	        while (true) {
	            try {
	                return Integer.parseInt(lireTexte(sc, message));
	            } catch (NumberFormatException e) {
	                System.out.println("Entrée invalide, réessaie.");
	            }
	        }
	    }

	    static long lireLong(Scanner sc, String message) {
	        while (true) {
	            try {
	                return Long.parseLong(lireTexte(sc, message));
	            } catch (NumberFormatException e) {
	                System.out.println("Entrée invalide, réessaie.");
	            }
	        }
	    }

	    static double lireDouble(Scanner sc, String message) {
	        while (true) {
	            try {
	                return Double.parseDouble(lireTexte(sc, message).replace(',', '.'));
	            } catch (NumberFormatException e) {
	                System.out.println("Entrée invalide, réessaie.");
	            }
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Stock stock = new Stock();
	        Administrateur gerant = new Administrateur("Jonas", 30, stock);
	        Client client = new Client("Client1", 20);

	        gerant.ajouterArticle("Clavier", 45.0, 10);
	        gerant.ajouterArticle("Souris", 25.0, 15);
	        gerant.ajouterArticle("Ecran", 200.0, 5);

	        int choix;
	        do {
	            System.out.println("\n===== MENU PRINCIPAL =====");
	            System.out.println("0 : Gérant");
	            System.out.println("1 : Client");
	            System.out.println("2 : Quitter");
	            choix = lireInt(sc, "Votre choix : ");

	            if (choix == 0) {
	                menuGerant(sc, gerant);
	            } else if (choix == 1) {
	                menuClient(sc, client, gerant.getStock());
	            } else if (choix != 2) {
	                System.out.println("Choix invalide.");
	            }
	        } while (choix != 2);

	        System.out.println("Au revoir !");
	        sc.close();
	    }

	    static void menuGerant(Scanner sc, Administrateur gerant) {
	        int c;
	        do {
	            System.out.println("\n--- Menu Gérant ---");
	            System.out.println("0 : Ajouter un article");
	            System.out.println("1 : Modifier un article");
	            System.out.println("2 : Supprimer un article");
	            System.out.println("3 : Afficher le stock");
	            System.out.println("4 : Afficher mes informations");
	            System.out.println("5 : Quitter");
	            c = lireInt(sc, "Votre choix : ");

	            switch (c) {
	                case 0:
	                    String nom = lireTexte(sc, "Nom : ");
	                    double prix = lireDouble(sc, "Prix : ");
	                    long qte = lireLong(sc, "Quantité : ");
	                    gerant.ajouterArticle(nom, prix, qte);
	                    System.out.println("Article ajouté.");
	                    break;
	                case 1:
	                    String ref = lireTexte(sc, "Référence de l'article : ");
	                    String nouveauNom = lireTexte(sc, "Nouveau nom : ");
	                    double nouveauPrix = lireDouble(sc, "Nouveau prix : ");
	                    long nouvelleQte = lireLong(sc, "Nouvelle quantité : ");
	                    gerant.modifierArticle(ref, nouveauNom, nouveauPrix, nouvelleQte);
	                    break;
	                case 2:
	                    gerant.supprimerArticle(lireTexte(sc, "Référence de l'article : "));
	                    break;
	                case 3:
	                    gerant.afficherStock();
	                    break;
	                case 4:
	                    System.out.println(gerant);
	                    break;
	                case 5:
	                    break;
	                default:
	                    System.out.println("Choix invalide.");
	            }
	        } while (c != 5);
	    }

	    static void menuClient(Scanner sc, Client client, Stock stock) {
	        System.out.println("\nBonjour cher/chère client(e)");
	        int c;
	        do {
	            System.out.println("\n--- Menu Client ---");
	            System.out.println("0 : Ajouter un article au panier");
	            System.out.println("1 : Consulter mon panier");
	            System.out.println("2 : Consulter les articles en stock");
	            System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
	            System.out.println("4 : Supprimer un article du panier");
	            System.out.println("5 : Finaliser la commande");
	            System.out.println("6 : Annuler la commande");
	            System.out.println("7 : Quitter");
	            c = lireInt(sc, "Votre choix : ");

	            switch (c) {
	                case 0:
	                    String ref = lireTexte(sc, "Référence de l'article : ");
	                    long qte = lireLong(sc, "Quantité souhaitée : ");
	                    client.ajouterAuPanier(stock, ref, qte);
	                    break;
	                case 1:
	                    client.afficherMonPanier();
	                    break;
	                case 2:
	                    int ordre = lireInt(sc, "1 : prix croissant, 2 : prix décroissant : ");
	                    if (ordre == 1) client.afficherStockCroissant(stock);
	                    else client.afficherStockDecroissant(stock);
	                    break;
	                case 3:
	                    String ref2 = lireTexte(sc, "Référence de l'article : ");
	                    long nouvelleQte = lireLong(sc, "Nouvelle quantité : ");
	                    client.mettreAjourQuantite(ref2, nouvelleQte);
	                    break;
	                case 4:
	                    client.supprimerArticle(lireTexte(sc, "Référence de l'article : "));
	                    break;
	                case 5:
	                    client.finaliserCommande(stock);
	                    break;
	                case 6:
	                    client.annulerCommande();
	                    System.out.println("Commande annulée, panier vidé.");
	                    break;
	                case 7:
	                    break;
	                default:
	                    System.out.println("Choix invalide.");
	            }
	        } while (c != 7);
	    }
	}



package Techstore2;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
public class Client extends Personne {

	    private ArrayList<Element> panier;
	    private static int idFacture = 0;

	    public Client(String nom, int age, ArrayList<Element> panier) {
	        super(nom, age);
	        this.panier = panier;
	    }

	    public Client(String nom, int age) {
	        super(nom, age);
	        this.panier = new ArrayList<Element>();
	    }

	    public ArrayList<Element> getPanier() { return panier; }
	    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

	    public Element trouverArticle(String reference) {
	        for (Element e : panier) {
	            if (e.getReferenceArticle().equals(reference)) {
	                return e;
	            }
	        }
	        return null;
	    }

	    public void ajouterAuPanier(Stock stock, String reference, long quantite) {
	        Element enStock = stock.trouverArticle(reference);
	        if (enStock == null) {
	            System.out.println("Article introuvable dans le stock.");
	            return;
	        }
	        Element dansPanier = trouverArticle(reference);
	        long dejaPris = (dansPanier == null) ? 0 : dansPanier.getQuantite();
	        if (quantite <= 0 || dejaPris + quantite > enStock.getQuantite()) {
	            System.out.println("Quantité invalide ou supérieure au stock disponible.");
	            return;
	        }
	        if (dansPanier != null) {
	            dansPanier.incrementerQuantite(quantite);
	        } else {
	            panier.add(new Element(enStock.getArticle(), quantite));
	        }
	        System.out.println("Article ajouté au panier.");
	    }

	    public void mettreAjourQuantite(String reference, long nouvelleQuantite) {
	        Element e = trouverArticle(reference);
	        if (e == null) {
	            System.out.println("Article introuvable dans le panier.");
	            return;
	        }
	        e.setQuantite(nouvelleQuantite);
	    }

	    public void supprimerArticle(String reference) {
	        Element e = trouverArticle(reference);
	        if (e != null) {
	            panier.remove(e);
	        } else {
	            System.out.println("Article introuvable dans le panier.");
	        }
	    }

	    public void annulerCommande() {
	        panier.clear();
	    }

	    @Override
	    public String toString() {
	        String s = "Client -> " + super.toString() + "\nPanier :\n";
	        for (Element e : panier) {
	            s += e + "\n";
	        }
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

	    public void finaliserCommande(Stock stock) {
	        if (panier.isEmpty()) {
	            System.out.println("Le panier est vide.");
	            return;
	        }
	        for (Element e : panier) {
	            Element enStock = stock.trouverArticle(e.getReferenceArticle());
	            if (enStock == null || e.getQuantite() > enStock.getQuantite()) {
	                System.out.println("Stock insuffisant pour : " + e.getNomArticle());
	                return;
	            }
	        }
	        double total = genererFacture();
	        System.out.println("Total de l'achat : " + total);
	        for (Element e : panier) {
	            stock.decrementerQuantiteArticle(e.getReferenceArticle(), e.getQuantite());
	        }
	        panier.clear();
	    }

	    double genererFacture() {
	        double total = 0;
	        String facture = "Article\tQuantite\tPrix unitaire\n";
	        String path = "factures/";
	        new File(path).mkdirs();
	        String file = path + "Facture_" + idFacture + "_" + System.currentTimeMillis() + ".txt";

	        for (Element e : getPanier()) {
	            total += e.getPrixArticle() * e.getQuantite();
	            facture += e.getReferenceArticle()
	                    + "\t\t\t" + e.getQuantite()
	                    + "\t\t\t" + e.getPrixArticle() + "\n";
	        }
	        facture += "\n------------------------------\n"

	                + "\t\tTotal :\t" + total;

	        try (BufferedWriter br = new BufferedWriter(new FileWriter(file))) {
	            br.write(facture + "\n\n");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        idFacture++;
	        return total;
	    }
	}



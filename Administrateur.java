package Techstore2;

public class Administrateur {
	private Stock stock;

    public Administrateur(String nom, int age) {
        super(nom,age );
        this.stock = new Stock();
    }

    public Administrateur(String nom, int age, Stock stock) {
        super(nom,age);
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

    public void modifierArticle(String reference, String nom, double prix, long quantite) {
        stock.modifierArticle(reference, nom, prix, quantite);
    }

    public void supprimerArticle(String reference) {
        stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur -> " + super.toString() + "\nStock :\n" + stock;
    }

}

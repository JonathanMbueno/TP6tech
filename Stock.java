package Techstore2;
import java.util.ArrayList;

public class Stock {


    private ArrayList<Element> articleList;

    public Stock() {
        this.articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = new ArrayList<Element>(articleList);
    }

    public Stock(ArrayList<String> noms, ArrayList<Double> prix,
                 ArrayList<Long> quantites) {
        this.articleList = new ArrayList<Element>();

        for (int i = 0; i < noms.size(); i++) {
            this.articleList.add(
                new Element(noms.get(i), prix.get(i), quantites.get(i))
            );
        }
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public void ajouterArticle(Article article, long quantite) {
        articleList.add(new Element(article, quantite));
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        articleList.add(new Element(nom, prix, quantite));
    }

    public Element trouverArticle(String reference) {
        for (Element e1 : articleList) {
            if (e1.getReferenceArticle().equals(reference)) {
                return e1;
            }
        }
        return null;
    }

    public void modifierArticle(String reference, String nom,
                                double prix, long quantite) {
        Element e1 = trouverArticle(reference);

        if (e1 != null) {
            e1.modifier(nom, prix, quantite);
        } else {
            System.out.println("Article introuvable.");
        }
    }

    public void supprimerArticle(String reference) {
        Element e1 = trouverArticle(reference);

        if (e1 != null) {
            articleList.remove(e1);
        } else {
            System.out.println("Article introuvable.");
        }
    }

    public void incrementerQuantiteArticle(String reference, long quantite) {
        Element e1 = trouverArticle(reference);

        if (e1 != null) {
            e1.incrementerQuantite(quantite);
        }
    }

    public void decrementerQuantiteArticle(String reference, long quantite) {
        Element e1 = trouverArticle(reference);

        if (e1 != null) {
            e1.decrementerQuantite(quantite);
        }
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";

        for (int i = 0; i < articleTable.length; i++) {
            articleDescription += articleTable[i].toString() + "\n";
        }

        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];

        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }

        for (int i = 0; i < articleTable.length - 1; i++) {
            for (int j = i + 1; j < articleTable.length; j++) {

                if (articleTable[i].getPrixArticle()
                        > articleTable[j].getPrixArticle()) {

                    Element temp = articleTable[i];
                    articleTable[i] = articleTable[j];
                    articleTable[j] = temp;
                }
            }
        }

        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();

        for (int i = 0; i < articleTable.length / 2; i++) {
            Element temp = articleTable[i];
            articleTable[i] = articleTable[articleTable.length - 1 - i];
            articleTable[articleTable.length - 1 - i] = temp;
        }

        System.out.println(toString(articleTable));
    }

    @Override
    public String toString() {
        String resultat = "";

        for (Element e1 : articleList) {
            resultat += e1.toString() + "\n";
        }

        return resultat;
    }
}


	
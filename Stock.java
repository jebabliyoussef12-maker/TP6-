import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/** Stock du magasin : liste d'éléments <article, quantité>. */
public class Stock {
    private ArrayList<Element> articleList = new ArrayList<>();

    public int getArticleNb() { return articleList.size(); }
    public ArrayList<Element> getArticleList() { return articleList; }

    /** Recherche un élément par référence (null s'il n'existe pas). */
    public Element trouver(String ref) {
        for (Element e : articleList)
            if (e.getReferenceArticle().equals(ref)) return e;
        return null;
    }

    /** Ajoute un élément, ou cumule la quantité si la référence existe déjà. */
    public void ajouter(Element nouveau) {
        Element existant = trouver(nouveau.getReferenceArticle());
        if (existant != null)
            existant.setQuantite(existant.getQuantite() + nouveau.getQuantite());
        else
            articleList.add(nouveau);
    }

    public boolean supprimer(String ref) {
        Element e = trouver(ref);
        return e != null && articleList.remove(e);
    }

    /** Retire une quantité du stock (utilisé à la finalisation de commande). */
    public void retirer(String ref, int qte) {
        Element e = trouver(ref);
        if (e == null) return;
        e.setQuantite(e.getQuantite() - qte);
        if (e.getQuantite() <= 0) articleList.remove(e);
    }

    // ---- Bouts de code fournis ----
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

    @Override
    public String toString() {
        return toString(articleList.toArray(new Element[0]));
    }
}

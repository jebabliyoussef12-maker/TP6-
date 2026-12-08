/** Couple <article, quantité> utilisé dans le stock et dans le panier. */
public class Element {
    private Article article;
    private int quantite;

    public Element(Article article, int quantite) {
        this.article = article;
        this.quantite = quantite;
    }

    public Article getArticle() { return article; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    // Raccourcis utilisés par les bouts de code fournis
    public String getReferenceArticle() { return article.getReference(); }
    public double getPrixArticle() { return article.getPrix(); }

    @Override
    public String toString() {
        return article + " x" + quantite;
    }
}

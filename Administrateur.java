/** Le gérant du store : hérite de Personne et gère un stock privé. */
public class Administrateur extends Personne {
    private Stock stock;

    // Constructeur 1 : stock vide
    public Administrateur(int id, String nom, String prenom) {
        super(id, nom, prenom);
        this.stock = new Stock();
    }

    // Constructeur 2 : stock passé en paramètre
    public Administrateur(int id, String nom, String prenom, Stock stock) {
        super(id, nom, prenom);
        this.stock = stock;
    }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    // Surcharge selon la catégorie de l'article
    public void ajouterArticle(String ref, String nom, double prix, int qte) {
        stock.ajouter(new Element(new Article(ref, nom, prix), qte));
    }

    public void ajouterArticle(String ref, String nom, double prix, int qte, int taille) {
        stock.ajouter(new Element(new Vetement(ref, nom, prix, taille), qte));
    }

    // Le booléen sert uniquement à distinguer la signature (catégorie Electronique)
    public void ajouterArticle(String ref, String nom, double prix, int qte, int garantie, boolean electro) {
        stock.ajouter(new Element(new Electronique(ref, nom, prix, garantie), qte));
    }

    public boolean modifierArticle(String ref, String nom, double prix, int qte) {
        Element e = stock.trouver(ref);
        if (e == null) return false;
        e.getArticle().setNom(nom);
        e.getArticle().setPrix(prix);
        e.setQuantite(qte);
        return true;
    }

    public boolean supprimerArticle(String ref) {
        return stock.supprimer(ref);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur " + super.toString() + "\nStock :\n" + stock;
    }
}

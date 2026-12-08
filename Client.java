import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/** Client : hérite de Personne et possède un panier privé. */
public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    // Constructeur avec panier fourni
    public Client(int id, String nom, String prenom, ArrayList<Element> panier) {
        super(id, nom, prenom);
        this.panier = panier;
    }

    // Constructeur avec panier initialement vide
    public Client(int id, String nom, String prenom) {
        this(id, nom, prenom, new ArrayList<>());
    }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String ref) {
        for (Element e : panier)
            if (e.getReferenceArticle().equals(ref)) return e;
        return null;
    }

    public void ajouterAuPanier(Stock stock, String ref, int qte) {
        Element dansStock = stock.trouver(ref);
        if (dansStock == null) {
            System.out.println("Article introuvable.");
            return;
        }
        Element dansPanier = trouverArticle(ref);
        int dejaPris = (dansPanier == null) ? 0 : dansPanier.getQuantite();
        if (qte <= 0 || dejaPris + qte > dansStock.getQuantite()) {
            System.out.println("Quantité invalide ou stock insuffisant.");
            return;
        }
        if (dansPanier != null) dansPanier.setQuantite(dejaPris + qte);
        else panier.add(new Element(dansStock.getArticle(), qte));
    }

    public void mettreAjourQuantite(String ref, int nouvelleQte) {
        Element e = trouverArticle(ref);
        if (e == null) {
            System.out.println("Article absent du panier.");
            return;
        }
        if (nouvelleQte <= 0) panier.remove(e);
        else e.setQuantite(nouvelleQte);
    }

    public void supprimerArticle(String ref) {
        Element e = trouverArticle(ref);
        if (e != null) panier.remove(e);
        else System.out.println("Article absent du panier.");
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        String s = "Client " + super.toString() + "\nPanier :\n";
        for (Element e : panier) s += "  " + e + "\n";
        return s;
    }

    public void afficherMonPanier() { System.out.println(this); }
    public void afficherStockCroissant(Stock stock) { stock.afficherCroissant(); }
    public void afficherStockDecroissant(Stock stock) { stock.afficherDecroissant(); }

    /** Génération de la facture (code fourni, personnalisé). */
    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String path = "factures/";               // chemin relatif, portable
        new File(path).mkdirs();                 // crée le dossier si besoin
        String file = path + "Facture_" + getId() + "_" + idFacture + "_"
                      + System.currentTimeMillis() + ".txt";   // nom unique
        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                     + "\t\t\t" + e.getQuantite()
                     + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n" + "\t\tTotal :\t" + total;
        try (BufferedWriter br = new BufferedWriter(new FileWriter(file))) {
            br.write(facture + "\n\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Panier vide.");
            return;
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " DT");
        for (Element e : panier) stock.retirer(e.getReferenceArticle(), e.getQuantite());
        panier.clear();
    }
}

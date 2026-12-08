import java.util.Scanner;

/** Programme principal : menus Gérant / Client / Quitter. */
public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur(1, "Ben Ali", "Ahmed", stock);
        Client client = new Client(2, "Trabelsi", "Sara");

        // Données de départ
        gerant.ajouterArticle("A1", "Clavier", 45.5, 10);
        gerant.ajouterArticle("A2", "Souris", 25.0, 15);
        gerant.ajouterArticle("A3", "Ecran24", 480.0, 5, 24, true);

        int choix;
        do {
            System.out.println("\n0 : Gérant | 1 : Client | 2 : Quitter");
            choix = Integer.parseInt(sc.nextLine().trim());
            if (choix == 0) menuGerant(gerant);
            else if (choix == 1) menuClient(client, gerant.getStock());
        } while (choix != 2);
        System.out.println("Au revoir.");
    }

    static void menuGerant(Administrateur g) {
        int c;
        do {
            System.out.println("\n0 : Ajouter | 1 : Modifier | 2 : Supprimer | 3 : Afficher stock | 4 : Quitter");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 0 -> {
                    System.out.print("Référence, nom, prix, quantité : ");
                    g.ajouterArticle(sc.next(), sc.next(), sc.nextDouble(), sc.nextInt());
                    sc.nextLine();
                }
                case 1 -> {
                    System.out.print("Référence, nouveau nom, prix, quantité : ");
                    boolean ok = g.modifierArticle(sc.next(), sc.next(), sc.nextDouble(), sc.nextInt());
                    sc.nextLine();
                    if (!ok) System.out.println("Référence introuvable.");
                }
                case 2 -> {
                    System.out.print("Référence : ");
                    if (!g.supprimerArticle(sc.nextLine().trim())) System.out.println("Référence introuvable.");
                }
                case 3 -> g.afficherStock();
                default -> { }
            }
        } while (c != 4);
    }

    static void menuClient(Client cl, Stock stock) {
        System.out.println("Bonjour cher/chère client(e)");
        int c;
        do {
            System.out.println("\n0 : Ajouter un article au panier\n1 : Consulter mon panier"
                + "\n2 : Consulter les articles en stock\n3 : Mettre à jour la quantité d'un article"
                + "\n4 : Supprimer un article du panier\n5 : Finaliser la commande"
                + "\n6 : Annuler la commande\n7 : Quitter");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 0 -> {
                    System.out.print("Référence et quantité : ");
                    cl.ajouterAuPanier(stock, sc.next(), sc.nextInt());
                    sc.nextLine();
                }
                case 1 -> cl.afficherMonPanier();
                case 2 -> {
                    System.out.print("1 : prix croissant, 2 : prix décroissant : ");
                    if (Integer.parseInt(sc.nextLine().trim()) == 1) cl.afficherStockCroissant(stock);
                    else cl.afficherStockDecroissant(stock);
                }
                case 3 -> {
                    System.out.print("Référence et nouvelle quantité : ");
                    cl.mettreAjourQuantite(sc.next(), sc.nextInt());
                    sc.nextLine();
                }
                case 4 -> {
                    System.out.print("Référence : ");
                    cl.supprimerArticle(sc.nextLine().trim());
                }
                case 5 -> cl.finaliserCommande(stock);
                case 6 -> cl.annulerCommande();
                default -> { }
            }
        } while (c != 7);
    }
}

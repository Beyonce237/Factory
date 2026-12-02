package factory.exemple2;

public class Client {
    public static void main(String[] args) {
        FabriqueProduit fabrique = new FabriqueProduit();
        String[] categories = {"A", "B", "C", "D"};

        for (String categorie : categories) {
            Produit produit = fabrique.createproduit(categorie);
            produit.methodeproduit();
        }
    }
}

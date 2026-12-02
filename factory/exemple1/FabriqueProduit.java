package factory.exemple1;

public class FabriqueProduit {
    public Produit createproduit(String categorie) {
        if (categorie == null) {
            throw new IllegalArgumentException("La catégorie est obligatoire.");
        }

        switch (categorie) {
            case "A":
                return new ProduitA();
            case "B":
                return new ProduitB();
            case "C":
                return new ProduitC();
            default:
                throw new IllegalArgumentException("Catégorie inconnue : " + categorie);
        }
    }
}

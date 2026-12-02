package factory.methode.exemple1;

public class Client {
    public static void main(String[] args) {
        ProduitFactory[] fabriques = {
            new ProduitFactoryA(),
            new ProduitFactoryB(),
            new ProduitFactoryC()
        };

        for (ProduitFactory fabrique : fabriques) {
            Produit produit = fabrique.getProduit();
            produit.methodeproduit();
        }
    }
}

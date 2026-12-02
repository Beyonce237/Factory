package factory.methode.exemple2;

public class Client {
    public static void main(String[] args) {
        ProduitFactory[] fabriques = {
            new ProduitFactoryA(),
            new ProduitFactoryB(),
            new ProduitFactoryC(),
            new ProduitFactoryD()
        };

        for (ProduitFactory fabrique : fabriques) {
            Produit produit = fabrique.getProduit();
            produit.methodeproduit();
        }
    }
}

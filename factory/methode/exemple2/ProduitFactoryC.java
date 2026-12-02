package factory.methode.exemple2;

public class ProduitFactoryC extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitC();
    }
}

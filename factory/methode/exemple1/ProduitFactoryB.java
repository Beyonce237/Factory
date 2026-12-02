package factory.methode.exemple1;

public class ProduitFactoryB extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitB();
    }
}

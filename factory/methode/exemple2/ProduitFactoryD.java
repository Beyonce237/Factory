package factory.methode.exemple2;

public class ProduitFactoryD extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitD();
    }
}

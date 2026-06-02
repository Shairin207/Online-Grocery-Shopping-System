import java.util.ArrayList;

public class GroceryStore {

    private ArrayList<Product> products =
            new ArrayList<>();

    public GroceryStore() {

        products.add(
            new Product(
                1,"Apple",
                250,20,
                Category.FRUITS));

        products.add(
            new Product(
                2,"Banana",
                120,30,
                Category.FRUITS));

        products.add(
            new Product(
                3,"Tomato",
                80,25,
                Category.VEGETABLES));

        products.add(
            new Product(
                4,"Milk",
                120,15,
                Category.DAIRY));

        products.add(
            new Product(
                5,"Coca Cola",
                60,40,
                Category.BEVERAGES));
    }

    public void showProducts() {

        for(Product p : products) {
            p.display();
        }
    }

    public Product getProduct(int id) {

        for(Product p : products) {

            if(p.getId()==id) {
                return p;
            }
        }

        return null;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }
}
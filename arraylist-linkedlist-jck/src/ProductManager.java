import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private List<Product> productList = new ArrayList<>();

    public void add(Product element) {
        productList.add(element);
    }

    public void displayList() {
        for(Product element : productList) {
            System.out.println(element);
        }
    }

    public void searchProducts(Product element) {
        String alert = "The product does not exist";
        for (Product e : productList) {
            if (e.getName().equals(element.getName())) {
                 alert = e.toString();
            }

        }
        System.out.print(alert);
    }

    public void editProduct(int editId, String newName) {
        String alert = "The product does not exist";
        for(Product e : productList) {
            if (e.getId() == editId) {
                e.setName(newName);
                alert = "Successfully corrected";
            }

        }
        System.out.println(alert);
    }

    public void deleteProduct(int deleteId) {
        productList.removeIf(product -> product.getId() == deleteId) ;
    }

    public void  sortAscending() {
        productList.sort((product1, product2) -> Integer.compare(product1.getProductPrice(), product2.getProductPrice()));
    }

    public void sortDecreasing() {
        productList.sort((product1,product2) -> Integer.compare(product2.getProductPrice(), product1.getProductPrice()));
    }
}

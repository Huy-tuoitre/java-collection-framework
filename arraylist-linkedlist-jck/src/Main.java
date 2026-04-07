public class Main {
    public static void main(String[] args) {
        ProductManager listProduct = new ProductManager();
        listProduct.add(new Product("Thanh", 001, 10000));  ;
        listProduct.add(new Product("Sơn", 002, 5000));
        listProduct.add(new Product("Huy", 003, 100000));

        listProduct.displayList();
        listProduct.sortDecreasing();
        listProduct.displayList();
    }
}

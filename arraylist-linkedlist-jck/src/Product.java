public class Product {
    private String name;
    private int id;
    private int productPrice;

    public Product(String name, int id, int productPrice) {
        this.name = name;
        this.id = id;
        this.productPrice = productPrice;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "Product id: " + id +
                "Product name: " + name +
                "Product Price: " + productPrice;
    }
}

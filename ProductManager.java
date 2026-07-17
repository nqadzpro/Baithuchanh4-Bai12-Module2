import java.util.LinkedList;
import java.util.List;

public class ProductManager {
    private List<Product> products = new LinkedList<>();
    public void addProduct(Product product) {
        products.add(product);
    }
    public ProductManager() {
    }
    private Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
    public void editProduct(int id, String newName, double newPrice) {
        Product product = findById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm");
            return;
        }
        product.setName(newName);
        product.setPrice(newPrice);
    }
    public void deleteProduct(int id) {
        Product product = findById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm");
        }
        products.remove(product);
    }
    public void displayProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }
    public void searchProduct(String keyword) {
        boolean found = false;
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm.");
        }
    }
    public void sortAscending() {
        products.sort((p1, p2) -> {
            return Double.compare(p1.getPrice(), p2.getPrice());
        });
    }
    public void sortDescending() {
        products.sort((p1, p2) -> {
            return Double.compare(p2.getPrice(), p1.getPrice());
        });
    }
}

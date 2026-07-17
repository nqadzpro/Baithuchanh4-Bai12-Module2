public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        manager.addProduct(new Product(1, "kẹo dẻo", 20000));
        manager.addProduct(new Product(2, "bánh nướng", 30000));
        manager.addProduct(new Product(3, "sữa", 25000));
        manager.displayProducts();
        manager.editProduct(1, "kẹo mút", 10000);
        manager.displayProducts();
        manager.deleteProduct(2);
        manager.displayProducts();
        manager.searchProduct("kẹo");
        manager.sortAscending();
        manager.displayProducts();
        manager.sortDescending();
        manager.displayProducts();
    }
}
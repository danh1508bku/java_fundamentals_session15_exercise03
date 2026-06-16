import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>(); // Sử dụng ArrayList để lưu trữ danh sách sản phẩm trong đơn
    }

    public int getOrderId() { return orderId; }

    public List<Product> getProducts() { return products; }

    // Thêm sản phẩm vào đơn hàng
    public void addProductToOrder(Product product) {
        this.products.add(product);
    }

    // Tính tổng tiền đơn hàng
    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + " | Số lượng sản phẩm: " + products.size() + " | Tổng tiền: " + calculateTotal() + "đ";
    }
}
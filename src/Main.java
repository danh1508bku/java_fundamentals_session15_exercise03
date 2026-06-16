import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo cấu trúc dữ liệu theo yêu cầu
        List<Product> productList = new ArrayList<>();
        Map<String, Order> orderMap = new HashMap<>(); // Key: Mã đơn hàng (String), Value: Đối tượng Order
        Scanner scanner = new Scanner(System.in);

        // Thêm sẵn vài sản phẩm mẫu để hệ thống sẵn sàng vận hành
        productList.add(new Product(101, "Mì Gói", 5000));
        productList.add(new Product(102, "Sữa Tươi", 12000));

        while (true) {
            System.out.println("\n================ MENU ================");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("======================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập vào một chữ số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: // Thêm sản phẩm
                    try {
                        System.out.print("Nhập ID sản phẩm: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập tên sản phẩm: ");
                        String name = scanner.nextLine();
                        System.out.print("Nhập giá sản phẩm: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        // Xử lý ngoại lệ nghiệp vụ: Giá sản phẩm <= 0
                        if (price <= 0) {
                            throw new InvalidPriceException("Giá sản phẩm phải lớn hơn 0!");
                        }

                        productList.add(new Product(id, name, price));
                        System.out.println("Thêm sản phẩm thành công!");
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi định dạng số nhập vào không hợp lệ!");
                    } catch (InvalidPriceException e) {
                        System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
                    }
                    break;

                case 2: // Xóa sản phẩm theo ID
                    try {
                        System.out.print("Nhập ID sản phẩm cần xóa: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());

                        boolean isRemoved = false;
                        for (int i = 0; i < productList.size(); i++) {
                            if (productList.get(i).getId() == deleteId) {
                                productList.remove(i);
                                isRemoved = true;
                                System.out.println("Xóa sản phẩm thành công.");
                                break;
                            }
                        }

                        // Xử lý ngoại lệ nghiệp vụ: Xóa sản phẩm không tồn tại
                        if (!isRemoved) {
                            throw new ProductNotFoundException("Không tìm thấy sản phẩm có ID " + deleteId + " để xóa!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID phải là số nguyên!");
                    } catch (ProductNotFoundException e) {
                        System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
                    }
                    break;

                case 3: // Hiển thị danh sách sản phẩm
                    if (productList.isEmpty()) {
                        System.out.println("Kho hàng trống.");
                    } else {
                        System.out.println("--- DANH SÁCH SẢN PHẨM TRONG KHO ---");
                        for (Product p : productList) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 4: // Tạo đơn hàng mới
                    try {
                        System.out.print("Nhập mã định danh đơn hàng (Ví dụ: HD01, HD02): ");
                        String codeKey = scanner.nextLine();
                        if (orderMap.containsKey(codeKey)) {
                            System.out.println("Mã đơn hàng này đã tồn tại trên hệ thống!");
                            break;
                        }
                        System.out.print("Nhập số thứ tự ID đơn hàng (Số nguyên): ");
                        int orderId = Integer.parseInt(scanner.nextLine());

                        Order newOrder = new Order(orderId);
                        orderMap.put(codeKey, newOrder);
                        System.out.println("Tạo đơn hàng [" + codeKey + "] thành công.");
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID đơn hàng phải là một số nguyên!");
                    }
                    break;

                case 5: // Thêm sản phẩm vào đơn hàng
                    try {
                        System.out.print("Nhập mã đơn hàng muốn thêm sản phẩm vào: ");
                        String searchOrderKey = scanner.nextLine();

                        // Kiểm tra ngoại lệ: Truy cập đơn hàng không tồn tại
                        if (!orderMap.containsKey(searchOrderKey)) {
                            throw new OrderNotFoundException("Đơn hàng '" + searchOrderKey + "' không tồn tại trên hệ thống!");
                        }

                        System.out.print("Nhập ID sản phẩm cần mua: ");
                        int searchProductId = Integer.parseInt(scanner.nextLine());

                        Product targetProduct = null;
                        for (Product p : productList) {
                            if (p.getId() == searchProductId) {
                                targetProduct = p;
                                break;
                            }
                        }

                        // Kiểm tra ngoại lệ: Thêm sản phẩm không có trong kho hàng
                        if (targetProduct == null) {
                            throw new ProductNotFoundException("Sản phẩm có ID " + searchProductId + " không tồn tại trong kho!");
                        }

                        // Thêm sản phẩm tìm thấy vào đối tượng Order lấy từ Map ra
                        Order order = orderMap.get(searchOrderKey);
                        order.addProductToOrder(targetProduct);
                        System.out.println("Đã thêm '" + targetProduct.getName() + "' vào đơn hàng " + searchOrderKey + ".");

                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID sản phẩm phải nhập dạng số!");
                    } catch (OrderNotFoundException | ProductNotFoundException e) {
                        System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
                    }
                    break;

                case 6: // Hiển thị chi tiết đơn hàng
                    try {
                        System.out.print("Nhập mã đơn hàng cần kiểm tra: ");
                        String viewKey = scanner.nextLine();

                        if (!orderMap.containsKey(viewKey)) {
                            throw new OrderNotFoundException("Không tìm thấy đơn hàng nào ứng với mã '" + viewKey + "'!");
                        }

                        Order currentOrder = orderMap.get(viewKey);
                        System.out.println("\n--- THÔNG TIN CHI TIẾT " + viewKey + " ---");
                        System.out.println(currentOrder);
                        System.out.println("Danh sách các món đã chọn:");
                        for (Product p : currentOrder.getProducts()) {
                            System.out.println("   -> " + p);
                        }
                    } catch (OrderNotFoundException e) {
                        System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Đang tắt hệ thống... Xin chào và hẹn gặp lại!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thao tác lại từ 0 đến 6!");
            }
        }
    }
}
package Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        boolean isExisted = products.stream().anyMatch(p -> p.getId() == product.getId());
        if (isExisted) {
            throw new InvalidProductException("ID đã tồn tại!");
        }
        products.add(product);
        System.out.println("Thêm thành công!");
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("==== Danh sách sản phẩm ====");

        products.forEach(p -> {
            System.out.println("Id: " + p.getId()
                    + " | Tên sản phẩm: " + p.getName()
                    + " | Giá: " + p.getPrice()
                    + " | Số lượng: " + p.getQuantity()
                    + " | Tên danh mục: " + p.getCategory()
            );
        });
    }

//    public void updateProduct(int id, int newQuantity) throws InvalidProductException {
//        Optional<Product> productOpt = products.stream()
//                .filter(p -> p.getId() == id)
//                .findFirst();
//
//        if (productOpt.isPresent()) {
//            productOpt.get().setQuantity(newQuantity);
//            System.out.println("Cập nhật thành công!");
//        } else {
//            throw new InvalidProductException("Sản phẩm ko tồn tại");
//        }
//    }

    public void deleteProduct() {
        int originalSize = products.size();
        products.removeIf(p -> p.getQuantity() == 0);
        System.out.println("Đã xóa những sản phẩm hết hàng.");
    }

    public static void main(String[] args) {
        Main manager = new Main();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    ========= PRODUCT MANAGEMENT SYSTEM =========
                    1. Thêm sản phẩm mới
                    2. Hiển thị danh sách sản phẩm
                    3. Cập nhật số lượng theo ID
                    4. Xóa sản phẩm đã hết hàng
                    5. Thoát chương trình
                    =============================================
                    Nhập lựa chọn: 
                    """);

            int choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Nhập ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nhập tên sản phẩm: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập giá: ");
                        double price = sc.nextInt();
                        System.out.print("Nhập số lượng kho: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nhập tên danh mục: ");
                        String category = sc.nextLine();
                        manager.addProduct(new Product(id, name, price, quantity, category));
                        break;
                    case 2:
                        manager.showProducts();
                        break;
                    case 3:
                        break;
                    case 4:
                        manager.deleteProduct();
                        break;
                    case 5:
                        System.out.println("Kết thúc chương trình!");
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (InvalidProductException e) {
                System.err.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Lỗi ko hợp lệ");
                sc.nextLine();
            }
        }
    }
}
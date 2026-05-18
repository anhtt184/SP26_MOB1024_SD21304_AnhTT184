package Views;

import Entities.Product;
import Repositories.ProductRepo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductView {
    // Hien thi du lieu
    public static void showAllProductList() {
        // Dung JDBC truy van du lieu
        ArrayList<Product> stdList = ProductRepo.getAll();
        // Hien thi du lieu
        stdList.forEach((x) -> {
            System.out.print(x.getId());
            System.out.print(" | ");
            System.out.print(x.getName());
            System.out.print(" | ");
            System.out.print(x.getPrice());
            System.out.print(" | ");
            System.out.println(x.getQuantity());
        });
    }

    public static void insert() {
        Product product = new Product();
        Scanner scn = new Scanner(System.in);

        System.out.println("Thêm thông tin Sản phẩm");

        System.out.print("Nhập 'Tên sản phẩm': ");
        // Du lieu nguoi dung nhap
        String name = scn.nextLine();
        product.setName(name);

        System.out.print("Nhập 'Giá': ");
        // Du lieu nguoi dung nhap
        int price = scn.nextInt();
        product.setPrice(price);

        System.out.print("Nhập 'Số lượng': ");
        // Du lieu nguoi dung nhap
        int quantity = scn.nextInt();
        product.setQuantity(quantity);

        ProductRepo.insert(product);
    }
}

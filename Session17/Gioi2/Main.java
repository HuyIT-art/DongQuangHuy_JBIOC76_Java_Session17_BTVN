package Session17.Gioi2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderManager om = new OrderManager();

        while (true) {
            System.out.println("\n===== SHOP =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Cập nhật khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Danh sách đơn hàng");
            System.out.println("5. Tìm theo khách hàng");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    om.addProduct(new Product(name, price));
                    break;

                case 2:
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Tên: ");
                    String n = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    om.updateCustomer(id, new Customer(n, email));
                    break;

                case 3:
                    System.out.print("Customer ID: ");
                    int cid = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập số sản phẩm: ");
                    int count = Integer.parseInt(sc.nextLine());

                    int[] ids = new int[count];
                    for (int i = 0; i < count; i++) {
                        System.out.print("Product ID " + (i+1) + ": ");
                        ids[i] = Integer.parseInt(sc.nextLine());
                    }

                    om.createOrder(cid, ids);
                    break;

                case 4:
                    om.listAllOrders();
                    break;

                case 5:
                    System.out.print("Customer ID: ");
                    om.getOrdersByCustomer(Integer.parseInt(sc.nextLine()));
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}

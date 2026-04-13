package Session17.Gioi2;

import java.sql.*;

public class OrderManager {


    public void addProduct(Product p) {
        try (Connection conn = DBConnection.getConnection()) {

            // Check trùng
            String check = "SELECT * FROM products WHERE name=?";
            PreparedStatement ps1 = conn.prepareStatement(check);
            ps1.setString(1, p.getName());
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                System.out.println("Sản phẩm đã tồn tại!");
                return;
            }

            String sql = "INSERT INTO products(name, price) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.executeUpdate();

            System.out.println("Thêm sản phẩm thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi addProduct: " + e.getMessage());
        }
    }


    public void updateCustomer(int id, Customer c) {
        try (Connection conn = DBConnection.getConnection()) {

            // Check tồn tại
            String check = "SELECT * FROM customers WHERE id=?";
            PreparedStatement ps1 = conn.prepareStatement(check);
            ps1.setInt(1, id);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println("Không tìm thấy khách hàng!");
                return;
            }

            String sql = "UPDATE customers SET name=?, email=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setInt(3, id);
            ps.executeUpdate();

            System.out.println("Cập nhật thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi updateCustomer: " + e.getMessage());
        }
    }

    public void createOrder(int customerId, int[] productIds) {
        try (Connection conn = DBConnection.getConnection()) {

            // Check customer tồn tại
            String checkCus = "SELECT * FROM customers WHERE id=?";
            PreparedStatement psCheck = conn.prepareStatement(checkCus);
            psCheck.setInt(1, customerId);
            ResultSet rsCus = psCheck.executeQuery();

            if (!rsCus.next()) {
                System.out.println("Khách hàng không tồn tại!");
                return;
            }

            double total = 0;

            String getPrice = "SELECT price FROM products WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(getPrice);

            for (int id : productIds) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    total += rs.getDouble("price");
                } else {
                    System.out.println("Product ID " + id + " không tồn tại!");
                    return;
                }
            }

            // Insert order
            String sql = "INSERT INTO orders(customer_id, order_date, total_amount) VALUES (?, CURRENT_DATE, ?)";
            PreparedStatement insert = conn.prepareStatement(sql);
            insert.setInt(1, customerId);
            insert.setDouble(2, total);
            insert.executeUpdate();

            System.out.println("Tạo đơn hàng thành công! Tổng tiền: " + total);

        } catch (Exception e) {
            System.out.println("Lỗi createOrder: " + e.getMessage());
        }
    }

    public void listAllOrders() {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT o.id, c.name, o.order_date, o.total_amount " +
                    "FROM orders o JOIN customers c ON o.customer_id = c.id";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDate("order_date") + " | " +
                                rs.getDouble("total_amount")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi listAllOrders: " + e.getMessage());
        }
    }

    public void getOrdersByCustomer(int customerId) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM orders WHERE customer_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getDate("order_date") + " | " +
                                rs.getDouble("total_amount")
                );
            }

            if (!found) {
                System.out.println("Không có đơn hàng!");
            }

        } catch (Exception e) {
            System.out.println("Lỗi getOrdersByCustomer: " + e.getMessage());
        }
    }
}
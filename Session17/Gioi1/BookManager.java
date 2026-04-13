package Session17.Gioi1;

import java.sql.*;

public class BookManager {

    // Check trùng
    private boolean isDuplicate(String title, String author) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM books WHERE title=? AND author=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            return false;
        }
    }

    // Thêm
    public void addBook(Book book) {
        if (isDuplicate(book.getTitle(), book.getAuthor())) {
            System.out.println("Sách đã tồn tại!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO books(title, author, published_year, price) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.executeUpdate();

            System.out.println("Thêm thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi thêm: " + e.getMessage());
        }
    }

    // Check tồn tại
    private boolean exists(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM books WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            return false;
        }
    }

    // Update
    public void updateBook(int id, Book book) {
        if (!exists(id)) {
            System.out.println("Không tìm thấy sách!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE books SET title=?, author=?, published_year=?, price=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);
            ps.executeUpdate();

            System.out.println("Cập nhật thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi update: " + e.getMessage());
        }
    }

    // Delete
    public void deleteBook(int id) {
        if (!exists(id)) {
            System.out.println("Không tìm thấy sách!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Xóa thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi xóa: " + e.getMessage());
        }
    }

    // Tìm theo tác giả
    public void findBooksByAuthor(String author) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM books WHERE author ILIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + author + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getDouble("price")
                );
            }

            if (!found) System.out.println("Không tìm thấy!");

        } catch (Exception e) {
            System.out.println("Lỗi tìm!");
        }
    }

    // List
    public void listAllBooks() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM books";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi list!");
        }
    }
}
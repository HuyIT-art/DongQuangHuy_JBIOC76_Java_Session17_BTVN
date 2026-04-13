package Session17.Kha2;

import java.sql.*;

public class TaskManagement {

    // Thêm
    public void addTask(String name, String status) {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("CALL add_task(?, ?)");
            cs.setString(1, name);
            cs.setString(2, status);
            cs.execute();
            System.out.println("Thêm thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // List
    public void listTasks() {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("SELECT * FROM list_tasks()");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("task_name") + " | " +
                                rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Update
    public void updateTaskStatus(int id, String status) {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("CALL update_task_status(?, ?)");
            cs.setInt(1, id);
            cs.setString(2, status);
            cs.execute();
            System.out.println("Cập nhật thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Delete
    public void deleteTask(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("CALL delete_task(?)");
            cs.setInt(1, id);
            cs.execute();
            System.out.println("Xóa thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Search
    public void searchTaskByName(String name) {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("SELECT * FROM search_task_by_name(?)");
            cs.setString(1, name);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("task_name") + " | " +
                                rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Statistics
    public void taskStatistics() {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("SELECT * FROM task_statistics()");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("status") + " : " +
                                rs.getInt("total")
                );
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}

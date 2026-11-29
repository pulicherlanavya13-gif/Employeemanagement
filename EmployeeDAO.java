import java.sql.*;

public class EmployeeDAO {

   
    public void insertEmployee(Employee e) {

        String query = "INSERT INTO employees VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee inserted successfully!");
            }

        } catch (SQLException ex) {
            System.out.println("Insert Error: " + ex.getMessage());
        }
    }

   
    public void searchEmployee(int employeeId) {

        String query = "SELECT * FROM employees WHERE employeeId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nEmployee Details:");
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));

            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException ex) {
            System.out.println("Search Error: " + ex.getMessage());
        }
    }

 
    public void updateSalary(int employeeId, double newSalary) {

        String query = "UPDATE employees SET salary=? WHERE employeeId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException ex) {
            System.out.println("Update Error: " + ex.getMessage());
        }
    }


    public void updateSalary(int employeeId, double percentage, boolean isPercentage) {

        String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(percentage + "% salary increment applied successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException ex) {
            System.out.println("Update Error: " + ex.getMessage());
        }
    }
}
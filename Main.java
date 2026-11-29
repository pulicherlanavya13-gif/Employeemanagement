public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(
                101, "Rahul", "Developer", 30000, "IT");

        Employee e2 = new Employee(
                102, "Priya", "Tester", 25000, "QA");

        Employee e3 = new Employee(
                103, "Arun", "Manager", 50000, "HR");

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        dao.searchEmployee(101);

       
        dao.updateSalary(101, 40000);

        dao.updateSalary(102, 10, true);

    
        System.out.println("\nAfter Salary Updates:");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}

public class EmployeePortal {

    public static class Employee {
      
        private static String companyName = "TechCorp";

       
        static {
            System.out.println();
            System.out.println("Class loaded! Company: " + companyName);
        }
       
        private String empId;
        private double salary;

      
        public Employee(String empId, double salary) {
            this.empId = empId;
            this.salary = salary;
        }

        
        public static void displayCompany() {
            System.out.println("Current Company: " + companyName);
        }

      
        public String getEmpId() {
            return empId;
        }

        public void setEmpId(String empId) {
            this.empId = empId;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }
    }

   
    public static void main(String[] args) {
        Employee.displayCompany();
        System.out.println();

        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("System Start -> User Logged In");
        System.out.println("--- StringBuilder Demo ---");
        System.out.println("Log Message: " + logBuilder.toString());
        System.out.println();

        Employee emp = new Employee("E923", 20270.0);

        System.out.println("--- Encapsulation Demo ---");
        System.out.println("Employee ID: " + emp.getEmpId());
        System.out.println("Employee Salary: $" + emp.getSalary());
    }
}
import java.util.List;

public class PayrollService {

    // PermanentEmployee permanentEmployee;
    // ContractedEmployee contractedEmployee;

    public PayrollService() {
        super();
    }

    public double calculateTotalSalary(List<Employee> employees) {

        double totalSalary = 0;
        for (Employee employee : employees) {
            double salary = employee.calculateSalary();

            totalSalary += salary;
        }

        return totalSalary;

    }

}

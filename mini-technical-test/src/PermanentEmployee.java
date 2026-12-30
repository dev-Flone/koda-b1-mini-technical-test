public class PermanentEmployee extends Employee {

    String name;
    double salary;
    double allowance;

    public PermanentEmployee(String name, double salary, double allowance) {
        super(name);
        this.salary = salary;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {

        double totalSalary = salary + allowance;

        return totalSalary;
    }

}

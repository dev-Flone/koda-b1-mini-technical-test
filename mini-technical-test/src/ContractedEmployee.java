public class ContractedEmployee extends Employee {

    String name;
    long workingHours;
    double hourlyRate;

    public ContractedEmployee(String name, long workingHours, double hourlyRate) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {

        double salary = workingHours * hourlyRate;

        return salary;
    }

}

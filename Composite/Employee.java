public class Employee extends OrganizationComponent {
    String name;
    int salary;
    public Employee(String name, int salary) {
        super(name);
        this.name = name;
        this.salary = salary;
    }
    @Override
    void display() {
        System.out.println("Name: " + name + " Salary: " + salary);
    }
    @Override
    int sum() {
        return salary;
    }
}

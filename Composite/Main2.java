public class Main2 {
    public static void main(String[] args) {
        Department dep1 = new Department("1");
        Department dep2 = new Department("2");
        Department dep3 = new Department("3");
        Employee emp1 = new Employee("Abdurachman", 600000);
        Employee emp2 = new Employee("Alexey", 500000);
        Employee emp3 = new Employee("Nikita", 400000);
        Employee emp4 = new Employee("Dmitriy", 300000);
        Employee emp5 = new Employee("Ratmir", 650000);
        Employee emp6 = new Employee("Darchan", 550000);
        Employee emp7 = new Employee("Elizar", 450000);
        Employee emp8 = new Employee("Daniil", 350000);
        Employee emp9 = new Employee("Xenia", 250000);
        Employee emp10 = new Employee("Ya", 200000);
        dep1.addChild(emp1);
        dep1.addChild(emp2);
        dep2.addChild(emp3);
        dep2.addChild(emp4);
        dep2.addChild(emp5);
        dep2.addChild(emp9);
        dep3.addChild(emp6);
        dep3.addChild(emp7);
        dep3.addChild(emp8);
        dep3.addChild(emp10);
        dep1.addChild(dep2);
        dep1.addChild(dep3);
        dep1.display();
        dep1.sum();
    }
}

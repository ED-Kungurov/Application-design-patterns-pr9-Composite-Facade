import java.util.ArrayList;

public class Department extends OrganizationComponent{
    ArrayList<OrganizationComponent> child = new ArrayList<>();
    String name;
    public Department(String name) {
        super(name);
        this.name = name;
    }
    @Override
    void addChild(OrganizationComponent child){
        this.child.add(child);
    }
    @Override
    void removeChild(OrganizationComponent child){
        this.child.remove(child);
    }
    @Override
    void display(){
        System.out.println("department name: " + name + " contains: " + child.size());
        for (OrganizationComponent component : child) {
            component.display();
        }
    }
    @Override
    int sum(){
        int summ = 0;
        System.out.print(name + " department sum: ");
        for (OrganizationComponent component : child) {
            summ += component.sum();
        }
        System.out.println(summ);
        return summ;
    }
}

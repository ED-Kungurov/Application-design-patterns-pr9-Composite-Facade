public abstract class OrganizationComponent {
    String name;
    public OrganizationComponent(String name) {
        this.name = name;
    }
    void addChild(OrganizationComponent child){
        throw new UnsupportedOperationException();
    }
    void removeChild(OrganizationComponent child){
        throw new UnsupportedOperationException();
    }
    abstract int sum();
    abstract void display();
}

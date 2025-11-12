public class RestaurantSystem {
    void orderFood(String food) {
        System.out.println("you ordered " + food);
    }
    void bookingTable(int number){
        System.out.println("you booked " + number);
    }
    void clearTable(int number){
        System.out.println(number + " cleared");
    }
    void undoOrder(String food){
        System.out.println("you unordered " + food);
    }
}

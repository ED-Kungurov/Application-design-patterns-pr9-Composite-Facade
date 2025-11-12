public class RestaurantFacade {
    RestaurantSystem system;
    public RestaurantFacade(RestaurantSystem system) {
        this.system = system;
    }
    void BookAndOrderFood(int TableNumber, String food){
        system.bookingTable(TableNumber);
        system.orderFood(food);
    }
    void UndoOrderFood(int TableNumber, String food){
        system.clearTable(TableNumber);
        system.undoOrder(food);
    }
}

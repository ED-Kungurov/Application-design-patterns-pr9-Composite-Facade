public class Main1 {
    public static void main(String[] args) {
        RestaurantSystem resSystem = new RestaurantSystem();
        RoomBookingSystem roomSystem = new RoomBookingSystem();
        RestaurantFacade resFacade = new RestaurantFacade(resSystem);
        RoomBookingFacade roomFacade = new RoomBookingFacade(roomSystem);
        resFacade.BookAndOrderFood(13, "Fish");
        System.out.println(" ");
        resFacade.UndoOrderFood(13, "Fish");
        System.out.println(" ");
        roomFacade.BookRoom(13, "12.01.26");
        System.out.println(" ");
        roomFacade.BookRoom(13, "12.01.26");
        System.out.println(" ");
        roomFacade.undoBookRoom(13, "12.01.26");
    }
}

public class RoomBookingFacade {
    RoomBookingSystem system;
    public RoomBookingFacade(RoomBookingSystem system) {
        this.system = system;
    }
    void BookRoom(int room, String time){
        system.isRoomAvailable(room, time);
        system.bookRoom(room, time, system.isRoomAvailable(room, time));
    }
    void undoBookRoom(int room, String time){
        system.cancelRoom(room, time);
        system.isRoomAvailable(room, time);
    }
}

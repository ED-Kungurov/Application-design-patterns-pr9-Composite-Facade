import java.util.ArrayList;

public class RoomBookingSystem {
    ArrayList<String> arr = new ArrayList<>();
    boolean isRoomAvailable(int room, String time){
        for(String s : arr){
            if(s.equals(time + room)){
                System.out.println("room is not available " + room + " " + time);
                return false;
            }
        }
        System.out.println("room is available " + room + " " + time);
        return true;
    }void bookRoom(int room, String time, boolean available){
        if(available){
            arr.add(time + room);
        }else{
            System.out.println(time + room + " is not available");
        }
    }void cancelRoom(int room, String time){
        arr.remove(time + room);
        System.out.println(time + room + " has been canceling");
    }
}

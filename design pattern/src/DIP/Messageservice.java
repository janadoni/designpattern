package DIP;

public class Messageservice implements Notificationchannel {
    @Override
    public void sendmsg() {
        System.out.println("msg sended successfully");
    }
}

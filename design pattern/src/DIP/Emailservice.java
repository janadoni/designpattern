package DIP;

public class Emailservice implements Notificationchannel {
    @Override
    public void sendmsg() {
        System.out.println("mail sended successfully");
    }
}

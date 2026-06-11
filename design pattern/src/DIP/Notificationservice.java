package DIP;

public class Notificationservice {
    private Notificationchannel notificationchannel;
    public Notificationservice(Notificationchannel notificationchannel){
        this.notificationchannel=notificationchannel;
    }
    public void senmsg(){

        notificationchannel.sendmsg();
    }


}


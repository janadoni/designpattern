package builderpatttern;

public class main {
    public static void main(String[] args) {
         car c=new car.carBuilder().setCarName("jana")
                .setCarStates("full").build();

        System.out.println(c);
    }
}

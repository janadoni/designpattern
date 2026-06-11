package factorypattern;

public class main {
    public static void main(String[] args) {
        FactroyInter n=factoryclass.register("car ");
        n.start();
    }
}

package prototype;

public class main  {
    public static void main(String[] args) {
        game n=new game("5","red");
        System.out.println(n.toString());
        game f=n.clone();
        System.out.println(f.toString());
        game v=new game("6","green");
        System.out.println(v.toString());
    }
}

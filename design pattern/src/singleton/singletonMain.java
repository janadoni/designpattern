package singleton;

public class singletonMain {
    public static void main(String[] args) {
        singleton c= singleton.getInstance();
        c.getDatabase();
        singleton c1= singleton.getInstance();
        c1.getDatabase();
        System.out.println(c1==c);
        genericsingleton<String> s1 = genericsingleton.getInstance(String.class);

        System.out.println(s1.getDatabase());
        System.out.println(s1.getApiKey());

    }
}

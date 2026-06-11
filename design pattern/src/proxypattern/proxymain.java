package proxypattern;

public class proxymain {
    public static void main(String[] args) {
        image img1=new proxy("resume.pdf");
        img1.display();
        img1.display();
    }
}

package compositepattern;

public class compositepatternmain{
    public static void main(String[] args) {
        menuComposite menu1=new menuItem("Tea","fresh tea",23);
        menuComposite menu2=new menuItem("Coffee","fresh coffee",21);
        menuComposite menu3=new menuItem("drink","fresh drink",23);
        menuComposite menu4=new menuItem("softdrink","fresh softdrink",21);
        menuSection g=new menuSection("Lunch");
        g.add(menu1);
        g.add(menu2);
        menuSection sub=new menuSection("lunchspecial");
        sub.add(menu3);
        sub.add(menu4);
        g.add(sub);
        g.print();
    }
}

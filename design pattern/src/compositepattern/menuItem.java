package compositepattern;

public class menuItem implements menuComposite{
    private String name;
    private String desc;
    private Integer price;

    public menuItem(String name,String desc,Integer price){
        this.name=name;
        this.desc=desc;
        this.price=price;
    }
    @Override
    public String toString(){

        return """
    {
        "name": "%s",
        "desc": "%s",
        "price": %s
    }
    """.formatted(name, desc, price);
    }

    @Override
    public void print() {
        System.out.println(toString());
    }
}

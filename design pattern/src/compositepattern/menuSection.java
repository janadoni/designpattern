package compositepattern;

import java.util.ArrayList;
import java.util.List;

public class menuSection implements menuComposite {
    private List<menuComposite> f=new ArrayList<>();
    private String menuSectionName;
    public menuSection(String menuSectionName){
        this.menuSectionName=menuSectionName;
    }

    public void add(menuComposite composite){
        f.add( composite);
    }

    @Override
    public void print() {
        System.out.println("Section Name : "+menuSectionName);
        for(menuComposite c:f){
            c.print();
        }
    }
}

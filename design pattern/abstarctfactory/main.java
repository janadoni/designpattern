package abstarctfactory;

public class main {
    private button button;
    private scrollbar scrollbar;

    public main(Uifactory uifactory){
        this.button=uifactory.creaButton();
        this.scrollbar= uifactory.creatScrollbar();
    }

    public static void main(String[] args) {
    main s=new main(new macfactory());
    s.button.button();
    s.scrollbar.Scrollbar();
    }
}

package abstarctfactory;

public class windowfactory implements Uifactory{

    @Override
    public button creaButton() {
        return new windowButton();
    }

    @Override
    public scrollbar creatScrollbar() {
        return new windowScrollbar();
    }
}

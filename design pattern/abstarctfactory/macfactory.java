package abstarctfactory;

public class macfactory implements Uifactory{

    @Override
    public button creaButton() {
        return new macButton();
    }

    @Override
    public scrollbar creatScrollbar() {
        return new macScrollbar();
    }
}

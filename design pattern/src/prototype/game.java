package prototype;

public class game implements prototype<game> {
    private String position;
    private String color;
    public game (String position,String color){
        this.color=color;
        this.position=position;
    }

    @Override
    public game clone() {
        return new game(this.position,this.color);
    }

    @Override
    public String toString(){
        return "game position :"+position+" color : "+color;
    }
}

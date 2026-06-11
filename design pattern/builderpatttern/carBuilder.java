package builderpatttern;

public class carBuilder {
    private String carname;
    private String numberpalate;
    private String seatfull;
    private String carstates;

    public carBuilder(){}
    public carBuilder setCarName(String carName){
        this.carname=carName;
        return this;
    }
    public carBuilder setNumberPalate(String numberPalate){
        this.carname=numberPalate;
        return this;
    }
    public carBuilder setSeatFull(String setSeatFull){
        this.carname=setSeatFull;
        return this;
    }
    public carBuilder setCarStates(String carStates){
        this.carname=carstates;
        return this;
    }
//    public car build(){
//        return new car(this);
//    }

  }

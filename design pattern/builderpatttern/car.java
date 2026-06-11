package builderpatttern;

public class car {
    private String carname;
    private String numberpalate;
    private String seatfull;
    private String carstates;

    private car(carBuilder carBuilder) {
        this.carname = carBuilder.carname;
        this.carstates=carBuilder.carstates;
        this.numberpalate=carBuilder.numberpalate;
        this.seatfull=carBuilder.seatfull;
    }

    public static class carBuilder {
        private String carname;
        private String numberpalate;
        private String seatfull;
        private String carstates;

        public carBuilder setCarName(String carName) {
            this.carname = carName;
            return this;
        }

        public carBuilder setNumberPalate(String numberPalate) {
            this.carname = numberPalate;
            return this;
        }

        public carBuilder setSeatFull(String setSeatFull) {
            this.carname = setSeatFull;
            return this;
        }

        public carBuilder setCarStates(String carStates) {
            this.carname = carstates;
            return this;
        }

        public car build() {
            return new car(this);
        }
    }
}


package Practice;

public class Car {
    private String color;
    private Seats seat;

    public Car(String color, Seats seat) {
        this.color = color;
        this.seat = seat;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Seats getSeat() {
        return seat;
    }

    public void setSeat(Seats seat) {
        this.seat = seat;
    }
}

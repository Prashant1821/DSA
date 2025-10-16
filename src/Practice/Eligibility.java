package Practice;

import java.util.*;
import java.util.stream.Collectors;

public class Eligibility implements Comparator<Eligibility>{
    private String technology;
    private int speed;

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Eligibility(String technology, int speed) {
        this.technology = technology;
        this.speed = speed;
    }



    @Override
    public int compare(Eligibility eligibility1, Eligibility eligibility2) {
        if(eligibility1.speed!=eligibility2.speed)
        {
            return eligibility2.speed-eligibility1.speed;
        }
        else
            return 0;
    }
}

package Practice;

import java.util.Comparator;

public class ResultComparator implements Comparator<Result> {
    @Override
    public int compare(Result o1, Result o2) {
        int i = o1.getScore().compareTo(o2.getScore())*-1; //For descending comparison
        if(i!=0)
            return i;
        return o1.getTimeTaken().compareTo(o2.getTimeTaken());
    }


}

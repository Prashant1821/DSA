package Practice;

public class HomeOwnership {

    protected String localHomeOwner;
    public static final HomeOwnership YES;
    public static final HomeOwnership NO;


    static {
        YES=new HomeOwnership("Yes",true);
        NO=new HomeOwnership("No",true);
    }
    protected HomeOwnership(String value, boolean isRegister)
    {
        this.localHomeOwner=value;
        if(isRegister)
        {
            System.out.println("Yes");
        }
    }
}

//FOR each food item on noshnow menu, this model class will hold the data
public class fooditemDetails {
    private String finame;
    private String fidescription;
    private double fiprice; //one-unit price
    private int fiimageid;
    private int fiquantity;
    public fooditemDetails(String finame, String fidescription, double fiprice, int fiimageid) {
        this.finame = finame; // assign name
        this.fidescription = fidescription;
        this.fiprice = fiprice;
        this.fiimageid = fiimageid;
        this.fiquantity = 1;
    }

    public String getfiName()
    {
        return finame;
    }
    public double getfiPrice()
    {
        return fiprice;
    }
    public String getfiDescription()
    {
        return fidescription;
    }
    public int getfiQuantity()
    {
        return fiquantity;
    }
    public int getfiImageResId()
    {
        return fiimageid;
    }
    public void setfiQuantity(int fiquantity)
    {
        this.fiquantity = fiquantity;
    }
}
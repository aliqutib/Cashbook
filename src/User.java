import java.util.ArrayList;

public class User
{
    String name;
    ArrayList<Costumer> user_Costumers = new ArrayList<Costumer>();

    public void addCostumerToUser(Costumer costumer)
    {
        user_Costumers.add(costumer);
    }
}
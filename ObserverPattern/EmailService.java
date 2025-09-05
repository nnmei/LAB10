package ObserverPattern;
import DataModels.*;

public class EmailService implements OrderObserver{

    @Override
    public void update(Order order) {
        System.out.println("");
    }
    
}

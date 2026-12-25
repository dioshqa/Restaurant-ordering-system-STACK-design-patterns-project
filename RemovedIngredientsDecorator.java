package restaurantorderingsystems;
import java.util.*;
public class RemovedIngredientsDecorator extends OrderItemDecoratorAPI {
 private final String removed;
 public RemovedIngredientsDecorator(MenuItemAPI item,String mask){super(item);String[] names={"Lettuce","Onion","Tomato","Pickles","House sauce"};List<String> list=new ArrayList<>();for(int i=0;i<5;i++)if(mask.charAt(i)=='1')list.add(names[i]);removed=String.join(", ",list);}
 public String getName(){return menuItem.getName()+" (No "+removed+")";}
 public double getPrice(){return menuItem.getPrice();}
 public void prepare(){menuItem.prepare();System.out.println("Kitchen instruction: omit "+removed);}
 public String toString(){return getName();}
}

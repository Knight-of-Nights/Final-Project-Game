public class Food {
    
private String [] Food = {"Small Berry", "Medium Berry", "Large Berry", "Pizza", "Large Pizza", "Extra Large Pizza", "Extra Cheesy Pizza", "Burger", "Cheeseburger", "Milk", "Soda", "Cheese Slice", "Cheese Wedge", "Cheese Wheel", "Chicken", "Shrimp"};
private int [] EffectHunger = {5, 10, 15, 15, 20, 25, 5, 10, 15, 5, 10, 15, 20, 30, 15, 10, };
//private int [] EffectJoy = { , }
//private int [] EffectSleep = { , }
//private int [] EffectHealth = { , }
//private int [] EffectAnger = { , }
//private int [] EffectSanity = { , }
private String Name; 
public String getName() {
    return Name;
}

public void setName(String name) {
    Name = name;
}

public int [] getEffectHunger() {
    return EffectHunger;
}

public void setEffectHunger(int [] effectHunger) {
    EffectHunger = effectHunger;
}

public Food(String name, int [] effectHunger) {
    Name = name;
    EffectHunger = effectHunger;
}

public Food(int [] effectHunger, String name) {
    EffectHunger = effectHunger;
    Name = name;
}

public String getRandomFood() {
    int randomIndex = (int) (Math.random() * Food.length);
    return Food[randomIndex];
    
}

public Food() {
    Name = getRandomFood();
    EffectHunger = getEffectHunger();
}
}
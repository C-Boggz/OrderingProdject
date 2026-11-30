import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Simulator {

    private int activeItems;
    private int[] difCheck;
    private int correctStreak;

    public Simulator(int activeItems) {
        this.activeItems = activeItems;
    }

    public void Simulate() {
        String[] allItems = {"apple", "goose", "rose", "shark", "poster"};
        Double[] allWeights = {9.0, 1.0, 1.0, 4.0, 1.0};
        int maxItems = 3;
        String[] items = makeItemSublist(allItems); 
        Double[] weights = makeWeightSublist(allWeights);
        boolean resetWeights = false;
        while (true) { 
            if (resetWeights) {
                items = makeItemSublist(allItems); 
                weights = makeWeightSublist(allWeights);
            }
            Generator gen = new Generator(maxItems , 1, items, weights);
            String[] order = gen.GenerateOrder();
            difCheck = new int[activeItems];
            orderSetsDifCheck(items, order);
            userInput(items, order);
            if (checkUserInput()) {
                IO.println("Correct!");
                correctStreak++;
            } 
            else {
                IO.println("Something went wrong");
                weights = produceUserFeedbackAndAdjust(items, weights);
                correctStreak = 0;
            }
            if(correctStreak > 2 && allItems.length > activeItems) {
                correctStreak = 0;
                activeItems++;
                maxItems++;
                resetWeights = true;
            }
            // IO.println("Active Items: " + activeItems);
            // IO.println("Streak: " + correctStreak);  
        }
        
    }

    private String[] makeItemSublist(String[] allItems) {
        String[] items = new String[activeItems];
        for (int i = 0; i < activeItems; i++) {
            items[i] = allItems[i];
        }
        return items;
    }

    private Double[] makeWeightSublist(Double[] allWeights) {
        Double[] weights = new Double[activeItems];
        for (int i = 0; i < activeItems; i++) {
            weights[i] = allWeights[i];
        }
        return weights;
    }

    private void orderSetsDifCheck(String[] items, String[] order) {
        for(int i = 0; i < order.length; i++) {
            int pos = Arrays.asList(items).indexOf(order[i]);
            difCheck[pos] += 1;
        }
    }

    private void userInput(String[] items, String[] order) {
        int UI = 1987;
        IO.println("------------------");
        IO.println("Please input the displayed order.");
        IO.println("999 to fininsh");
        IO.println("-1 to void an item from the next input (don't try this it doesn't work yet)");
        IO.println("------------------");
        // prints THE ORDERED ITEMS into terminal
        for(int i = 0; i < order.length; i++) {
            IO.println(order[i]);
        } 
        while(UI != 999) {
            IO.println("------------------");
            // prints the FULL LIST OF ITEMS that the user can input
            for(int i = 0; i < activeItems; i++) {
                IO.println((i+1) + " " + items[i]);
            }
            try {
                UI = Integer.parseInt(IO.readln(":"));
                if (UI == -1) {
                    IO.println("------------------");
                    IO.println("VOID MODE: NEXT ITEM ENTERED IS REMOVED");
                    UI = Integer.parseInt(IO.readln(":"));
                    difCheck[(UI-1)] += 1;
                    IO.println("ITEM REMOVED");
                    
                }
                else {
                difCheck[(UI-1)] -= 1;
                }  
            } catch (NumberFormatException e) {
                IO.println("Please only put in numbers; use 999 to confirm you are done");
            } catch (ArrayIndexOutOfBoundsException e) {
                IO.println("User Input Finished");
            }
        }
    }

    private Double[] produceUserFeedbackAndAdjust(String[] items, Double[] weights) {
        Double[] newWeights = weights;
        for(int i = 0; i < difCheck.length; i++) {
            if(difCheck[i] > 0) {
                IO.println("it looks like you put " + (difCheck[i]) + " less " + items[i] + " than you should have.");
                newWeights[i] += 1;
            }
            else if(difCheck[i] < 0) {
                IO.println("it looks like you put " + (difCheck[i] * -1) + " extra " + items[i] + ".");
                newWeights[i] += 1;
            }
        }
        return newWeights;
    }

    public Boolean checkUserInput() {
        for(int i = 0; i < difCheck.length; i++) {
            if (difCheck[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public int getActiveItems() {
        return this.activeItems;
    }

    public void setActiveItems(int activeItems) {
        this.activeItems = activeItems;
    }

    public int[] getDifCheck() {
        return this.difCheck;
    }

    public void setDifCheck(int[] difCheck) {
        this.difCheck = difCheck;
    }
}

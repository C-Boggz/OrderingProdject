public class Simulator {

    private int activeItems;
    private int[] difCheck;

public Simulator(int activeItems) {
    this.activeItems = activeItems;
}
    
  public void Simulate() {
        while (true) {
            String[] allItems = {"apple", "goose", "rose", "shark", "poster"};
            String[] items = makeItemSublist(allItems); 
            Double[] allWeights = {999.0, 1.0, 1.0, 4.0, 1.0};
            Double[] weights = makeWeightSublist(allWeights);
            Generator gen = new Generator(3 , 1, items, weights);
            String[] order = gen.GenerateOrder();
            difCheck = new int[activeItems];
            orderSetsDifCheck(items, order);
            userInput(items, order);
            if (checkUserInput()) {
                IO.println("Correct!");
            } 
            else {
                IO.println("Something went wrong");
            }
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
  // WILL ONLY RETURN FALSE USERINPUT IS NOT YET COMPLETED
  public Boolean checkUserInput() {
        for(int i = 0; i < difCheck.length; i++) {
            if (difCheck[i] != 0) {
                return false;
            }
        }
        return true;
    }
    private void userInput(String[] items, String[] order) {
        //NEEDS TO BE DONE 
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


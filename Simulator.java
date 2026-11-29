public class Simulator {

    private int activeItems;
    private int[] difCheck;

  public void Simulate() {
        while (true) {
            String[] items = {"apple", "goose", "rose", "shark", "poster"};
            Double[] weights = {999.0, 1.0, 1.0, 4.0, 1.0};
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
}

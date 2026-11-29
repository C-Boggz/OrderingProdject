// generates random items, used by the simulator class to create orders

public class Generator {
    private int maxItems;
    private int minItems; 
    private String[] items;
    private Double[] weights;
    
    //Contructor
    public Generator(int maxItems, int minItems, String[] items, Double[] weights) {
        this.maxItems = maxItems;
        this.minItems = minItems;
        this.items = items;
        this.weights = weights;
    }

   

    // Generates a list of items that were "ordered" (refernces multiple other methods)
    public String[] GenerateOrder() {
        NormalizeWeights();
        int itemCount = this.GenerateItemCount();
        String[] order = new String[itemCount];
       for (int i = 0; i < itemCount; i++) {
            double rand = Math.random();
            order[i] = GenerateItem(rand);
       }
        return order;
    }

    // creates a single item per run that is passed to generate order method
    private String GenerateItem(Double rand) {
        Double total = this.weights[0];
        for (int i = 1; i < this.weights.length; i++) {
            if (rand > total) {
                total += this.weights[i];
            }
            else {
                return this.items[i - 1];
            }
        }
        return this.items[this.weights.length -1];
    }

    // norlizer method
    public void NormalizeWeights() {
        Double total = 0.0;
        Double[] weights = this.weights;
        for (int i = 0; i < weights.length; i++) {
            total += weights[i];
        }
        for (int i = 0; i < weights.length; i++) {
            weights[i] = weights[i]/total;
            // IO.println(weights[i]); 
            // prints weights after normalizing
        }
    } 

    // # of items going to be generated 
    public int GenerateItemCount() {
        int delta = maxItems - minItems;
        int count = (minItems + (int) Math.round(Math.random() * delta));
        IO.println("Items ordered: " + count);
        return count;
    }

    ///////// getter methods
    //get Max Item 
    public int GetMaxItems() {
        return this.maxItems;
    }
    //get Min Items
    public int GetMinItems() {
        return this.minItems;
    }
    //get Items (like the active menu)
    public String[] getItems() {
        return this.items;
    }
    //get item weights 
    public double[] getWeights() {
        return this.weights;
    }

    ///////// setter methods
    //set Max Items
    public void SetMaxItems(int x) {
        this.maxItems = x;
    }
    //set Min Items
    public void SetMinItems(int x) {
        this.minItems = x;
    }
    //set Items (the active menu)
    public void SetItems(String[] x) {
        this.items = x;
    }
    //set Weights
    public void SetWeights(Double[] x) {
        this.weights = x;
    }

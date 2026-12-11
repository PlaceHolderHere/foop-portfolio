public class CoopItem{
    private String name;
    private double price;
    private int stock;
    
    // Constructors
    public CoopItem(){}
    public CoopItem(String name, double price, int stock){
        this.name = name;
        this.setPrice(price);
        this.stock = stock;
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%n", this.name);
        System.out.printf("Price: P%.2f%n", this.price);
        System.out.printf("Stock: %d%n", this.stock);
    }
    
    // Setters
    public void setName(String name){
        this.name = name;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }

    
    // Getters
    public String getName(){
        return this.name;
    }
    public double getPrice(){
        return this.price;
    }
    public int getQuantity(){
        return this.stock;
    }
}
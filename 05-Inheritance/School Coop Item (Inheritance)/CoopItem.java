public class CoopItem{
    private String name;
    private double price;
    
    public CoopItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    public String getName(){
        return this.name;
    }
    
    public double getPrice(){
        return this.price;
    }
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%n", this.name);
        System.out.printf("Price: P%.2f%n", this.price);
    }
}
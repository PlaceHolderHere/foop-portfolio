public class Uniform extends CoopItem{
    private String size;
    
    public Uniform(String name, double price, String size){
        super(name, price);
        setSize(size);
    }
    
    public String getSize(){
        return this.size;
    }
    
    public void setSize(String size){
        if (size.equals("S")){
            this.size = size;
        }
        else if (size.equals("M")){
            this.size = size;
        }
        else if (size.equals("L")){
            this.size = size;
        }
        else if (size.equals("XL")){
            this.size = size;
        }
        else{
            System.out.printf("Invalid size: %s. Only S, M, L, or XL is allowed.%n", size);
        }
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Size: %s", this.size);
    }
}
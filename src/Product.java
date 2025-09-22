public abstract class Product implements Purchasable {

    // fields
    private String name;
    private String brand;
    private int price;
    private int quantity;
    private String description;
    private String category;

    // constructors
    public Product(String name){
        this(name, "Unknown", 0, 0, "No description", "Unknown");
    }

    public Product(String name, String brand, int price, int quantity, String description, String category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
        this.category = category;
    }

    public Product() {

    }

    @Override
    public abstract void purchase();

    protected void finalize() throws Throwable {
        System.out.println("Product " + name + " is deleted...");
    }

    public void printProduct(){
        System.out.println("===============================");
        System.out.println("Product Name: " + name);
        System.out.println("Product Brand: " + brand);
        System.out.println("Product Price: " + price);
        System.out.println("Product Quantity: " + quantity);
        System.out.println("Product Description: " + description);
        System.out.println("Product Category: " + category);
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getPrice() { return price;}
    public void setPrice(int price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public  int getCount(){ return quantity; }
    public void setCount(int count){ quantity = count; }
}

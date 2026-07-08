
package storefront.products;


public class CombatGear implements Comparable<CombatGear> {
    private String name;
    private String description;
    private int price;
    private int storeQuantity;

    
    public CombatGear(String name, String description, int price, int storeQuantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.storeQuantity = storeQuantity;
    }
    
    public String getName() {
        return name;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    
    public String getDescription() {
        return description;
    }

    
    public void setDescription(String description) {
        this.description = description;
    }

    
    public int getPrice() {
        return price;
    }

    
    public void setPrice(int price) {
        this.price = price;
    }

    
    public int getStoreQuantity() {
        return storeQuantity;
    }

    
    public void setStoreQuantity(int quantity) {
        this.storeQuantity = quantity;
    }

    
    @Override
    public String toString() {
        return String.format("$%d - %s (%d in stock) - %s", this.getPrice(), this.getName(), this.getStoreQuantity(), this.getDescription()); 
    }

    
    @Override
    public int compareTo(CombatGear other) {
        int nameComparison = this.name.compareToIgnoreCase(other.name);

        if (nameComparison != 0) {
            return nameComparison; 
        }

        
        return Integer.compare(this.price, other.price);
    }
}
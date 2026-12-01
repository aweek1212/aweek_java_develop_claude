package shop.domain;

public class Item {
    private long id;
    private String name;
    private int price;
    private int stockQuantity;

    public Item(String name, int price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean addStock(int quantity) {
        if (quantity <= 0) {
            return false;
        }
        stockQuantity += quantity;
        return true;
    }

    public boolean removeStock(int quantity) {
        if (quantity <= 0) {
            return false;
        }
        if (quantity > stockQuantity) {
            return false;
        }
        stockQuantity -= quantity;
        return true;
    }

    public boolean isSoldOut() {
        return stockQuantity == 0;
    }

}


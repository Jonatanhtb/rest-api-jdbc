package jiu.ac.rest_api_jdbc.model;

public class Purchase {

    private int purchaseId;
    private int userId;
    private int drugId;
    private int quantity;
    private double totalPrice;

    public Purchase() {}

    public Purchase(int purchaseId, int userId, int drugId, int quantity, double totalPrice) {
        this.purchaseId = purchaseId;
        this.userId = userId;
        this.drugId = drugId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getDrugId() {
        return drugId;
    }

    public void setDrugId(int drugId) {
        this.drugId = drugId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Purchase{" +
                "purchaseId=" + purchaseId +
                ", userId=" + userId +
                ", drugId=" + drugId +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                '}';
    }
}

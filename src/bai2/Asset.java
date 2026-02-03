package bai2;

public abstract class Asset {
    public String assetCode;
    public String name;
    public double purchasePrice;
    public abstract double getMarketValue()   ;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public Asset() {
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }
    public void show(){
        System.out.println("Asset Code: "+assetCode);
        System.out.println("Name: "+name);
        System.out.println("Purchase Price: "+purchasePrice);
    }
}

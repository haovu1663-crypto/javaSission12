package bai2;

public class NetworkDevice extends Asset{
 public String   numberOfPorts;
 public final static  double khauhao =1/10;

    public NetworkDevice() {
    }

    public NetworkDevice(String assetCode, String name, double purchasePrice, String numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    public String getNumberOfPorts() {
        return numberOfPorts;
    }

    public void setNumberOfPorts(String numberOfPorts) {
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice-(purchasePrice*khauhao);
    }

    @Override
    public void show() {
        super.show();
        System.out.println("number of ports: "+numberOfPorts);
        System.out.println("chiêt khấu là 10 %");
        System.out.println("giá thi trươờng là : "+getMarketValue());
    }
}

package twosixtwo;

public class Walmart {
	private String name;
	private long barcode;
	private String productType;
	private String productName;
	
	
	public String getName() {
		return name;
		
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getBarcode() {
		return barcode;
	}
	public void setBarcode(long barcode) {
		this.barcode = barcode;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Walmart(String name, long barcode, String productType, String productName) {
		super();
		this.name = name;
		this.barcode = barcode;
		this.productType = productType;
		this.productName = productName;
	}
	public double calculateTotalBill ( double cost ) {
		double tax = 0.0;

        if (productType.equals("ElectricalItems")) {
            tax = 0.5;
        } 
        else if (productType.equals("Grocery")) {
            tax = 0.3;
        } 
        else if (productType.equals("Garments")) {
            tax = 0.6;
        }

        return (cost * tax) + cost;
		
	}

}

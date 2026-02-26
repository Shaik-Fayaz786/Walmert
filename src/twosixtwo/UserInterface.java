package twosixtwo;

import java.util.Scanner;
public class UserInterface {
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter the Name");
		String name = sc.nextLine();
		
		System.out.println("Enter the Barcode");
		long barcode = sc.nextLong();
		sc.nextLine();
		
		
		
		System.out.println("Enter the Product Type");
		String productType = sc.nextLine();
		
		if (!(productType.equals("ElectricalItems") || 
	              productType.equals("Grocery") || 
	              productType.equals("Garments"))) {

	            System.out.println("Invalid Product Type");
	            return;
	        }
		System.out.println("Enter the Product Name");
        String productName = sc.nextLine();

        System.out.println("Enter the price of the item");
        double price = sc.nextDouble();
        
        Walmart walmart = new Walmart(name, barcode, productType, productName);
        
        double billAmount = walmart.calculateTotalBill(price);
        
        System.out.println("Name : " + walmart.getName());
        System.out.println("Barcode : " + walmart.getBarcode());
        System.out.println("Product Type : " + walmart.getProductType());
        System.out.println("Product Name : " + walmart.getProductName());
        System.out.println("Bill Amount : " + billAmount);

        sc.close();
		
		
	}

}

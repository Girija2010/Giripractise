package org.add;

public class Greenstech {
	//4
	private void greensomr() {
		System.out.println("-----Address-----");
	}
	
	private void greensomr(int num, String street) {
		System.out.println(num);
		System.out.println(street);
	}

	private void greensomr(String area, int ano, long pincode) {
		System.out.println(area);
		System.out.println(ano);
		System.out.println(pincode);
		
		
	}
	
	public static void main(String[] args) {
		Greenstech g = new Greenstech();
		g.greensomr();
		g.greensomr(16, "Kabali st");
		g.greensomr("Porur", 24, 600116l);
		
		
	}
}

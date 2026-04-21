package pizza;

public class BP_pizza {
	private double pizza;
	private double chickenpizza;
	private double onionpizza;
	private double cornpizza;
	private double mushroompizza;
	private double tandooripizza;
	private double doublecheesepizza;
	private int extracheese;
	private int extratoppings;

	public double getPizza() {
		return pizza;
	}

	public void setPizza(double pizza) {
		this.pizza = pizza;
	}

	public double getChickenpizza() {
		return chickenpizza;
	}

	public void setChickenpizza(double chickenpizza) {
		this.chickenpizza = chickenpizza;
	}

	public double getOnionpizza() {
		return onionpizza;
	}

	public void setOnionpizza(double onionpizza) {
		this.onionpizza = onionpizza;
	}

	public double getCornpizza() {
		return cornpizza;
	}

	public void setCornpizza(double cornpizza) {
		this.cornpizza = cornpizza;
	}

	public double getMushroompizza() {
		return mushroompizza;
	}

	public void setMushroompizza(double mushroompizza) {
		this.mushroompizza = mushroompizza;
	}

	public double getTandooripizza() {
		return tandooripizza;
	}

	public void setTandooripizza(double tandooripizza) {
		this.tandooripizza = tandooripizza;
	}

	public double getDoublecheesepizza() {
		return doublecheesepizza;
	}

	public void setDoublecheesepizza(double doublecheesepizza) {
		this.doublecheesepizza = doublecheesepizza;
	}

	public int getextraCheese() {
		return extracheese;
	}

	public void setextraCheese(int cheese) {
		this.extracheese = cheese;
	}

	public int getExtratoppings() {
		return extratoppings;
	}

	public void setExtratoppings(int extratoppings) {
		this.extratoppings = extratoppings;
	}

	public BP_pizza() {
		super();
		this.pizza = 120;
		this.chickenpizza = 250;
		this.onionpizza = 150;
		this.cornpizza = 180;
		this.mushroompizza = 200;
		this.tandooripizza = 350;
		this.doublecheesepizza = 200;
		this.extracheese = 40;
		this.extratoppings = 50;
	}

	@Override
	public String toString() {
		return "1. pizza = " + pizza + "\n" + "2. chickenpizza = " + chickenpizza +  "\n" +"3. onionpizza = " + onionpizza
				+  "\n" + "4. cornpizza = " + cornpizza +  "\n" + "5. mushroompizza = " + mushroompizza +  "\n" + "6. tandooripizza = " + tandooripizza
				+  "\n" + "7. doublecheesepizza = " + doublecheesepizza;
	}
	
	
}

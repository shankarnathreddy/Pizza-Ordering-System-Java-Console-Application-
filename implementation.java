package pizza;

public class implementation implements orders{
	BP_pizza res = new BP_pizza();
	
	public int addcheese() {
		System.out.println("ExtraChesse - " + res.getextraCheese());
		return res.getextraCheese();
	}

	public int addtoppings() {
		System.out.println("ExtraToppings - " + res.getExtratoppings());
		return res.getExtratoppings();
	}

}

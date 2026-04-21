package pizza;

import java.util.Scanner;

public class customers {
	public static double extra(Scanner sc,implementation im) {
		double add = 0;
		System.out.println("Do You need ExtraChesse");
		String an = sc.next();
		if(an.equalsIgnoreCase("yes")) {
			add = add + im.addcheese();
		}
		System.out.println("Do You need ExtraToppings");
		String ans = sc.next();
		if(ans.equalsIgnoreCase("yes")) {
			add = add + im.addtoppings();
		}
		return add ;
	}
	public static void main(String[] args) {
		BP_pizza res = new BP_pizza();
		implementation im = new implementation();
		double Grandtotal = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("🍕🍕🛖🛖   Welcome to Pizza Hut   🍕🍕🛖🛖");
		System.out.println("WOULD LIKE TO SEE OUR MENU '(Yes/No)'");
		String answer = sc.next();
		if (answer.equalsIgnoreCase("yes")) {
			System.out.println(" ======  PIZZA'S  ======");
			System.out.println(res);
			System.out.println("--- Order The Pizza You Like ---");
			while(true) {
				System.out.println("Enter '1-7' From MENU / '0' to Exit");
				int order = sc.nextInt();
				if(order == 1) {
					System.out.println("Pizza - " + res.getPizza());	
					double extra = extra(sc,im);
					double pizza = res.getPizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 2) {
					System.out.println("Chicken Pizza - " + res.getChickenpizza());	
					double extra = extra(sc,im);
					double pizza = res.getChickenpizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 3) {
					System.out.println("Onion Pizza - " + res.getOnionpizza());	
					double extra = extra(sc,im);
					double pizza = res.getOnionpizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 4) {
					System.out.println("Corn Pizza - " + res.getCornpizza());
					double extra = extra(sc,im);
					double pizza = res.getCornpizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 5) {
					System.out.println("Mushroom Pizza - " + res.getMushroompizza());
					double extra = extra(sc,im);
					double pizza = res.getMushroompizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 6) {
					System.out.println("Tandoori Pizza - " + res.getTandooripizza());
					double extra = extra(sc,im);
					double pizza = res.getTandooripizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 7) {
					System.out.println("doubleCheese Pizza - " + res.getDoublecheesepizza());	
					double extra = extra(sc,im);
					double pizza = res.getDoublecheesepizza();
					double total = extra + pizza;
					Grandtotal = Grandtotal + total;
					System.out.println("Total pizza - " + total);
				}
				else if(order == 0) {
					System.out.println("Toatl Pizza Bill -" + Grandtotal);
					System.out.println("Thank You Visit Again");
					break;
				}
				else {
					System.out.println("Enter 1 to 7 From MENU");
				}
			}
		}
		else if (answer.equalsIgnoreCase("No")) {
			System.out.println("Thank You Visit Us Again");
		}
		else
		{
			System.out.println("Please Enter Valid Answer");
		}
	}
}


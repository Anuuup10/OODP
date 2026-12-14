package Tutorial;

class Competitors {
 void getOverallScore() {
     System.out.println("Overall score of Competitor");
 }
}

class Shooters extends Competitors {
 void displayGunType() {
     System.out.println("Gun Type: Sniper Rifle");
 }
}

public class Task5 {
	 public static void main(String[] args) {
	     Competitors c = new Shooters();

	     if (c instanceof Shooters) {
	         Shooters s = (Shooters) c;
	         s.displayGunType();
	     } else {
	         System.out.println("Object cannot be downcast to Shooter.");
	     }
	 }
}

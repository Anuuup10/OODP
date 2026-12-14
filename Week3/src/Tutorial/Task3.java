package Tutorial;

class Competitor {
 void getOverallScore() {
     System.out.println("Overall score of Competitor");
 }
}

class Shooter extends Competitor {
 @Override
 void getOverallScore() {
     System.out.println("Overall score of Shooter: 95");
 }
}

public class Task3 {
	 public static void main(String[] args) {
	     Competitor c = new Shooter();
	     c.getOverallScore();
	 }
}

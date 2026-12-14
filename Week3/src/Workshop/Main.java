package Workshop;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		// 1 & 2. Encapsulation & Validation
		Name name = new Name("Anup", "Chaudhary");
		AnupCompetitor c1 = new AnupCompetitor(101, name, "Beginner", "Nepal", 80);
		c1.setLevel("Intermediate");
		c1.setLevel("Pro"); // invalid -> prints error

		// 3. Immutable Name (no setters, final fields)
		System.out.println("Name: " + name.getFullName());

		// 4 & 5. Polymorphism (Overriding & Overloading)
		AnupCompetitor c = new AdvancedCompetitor(102, name, "Nepal", 80); // upcasting
		System.out.println("Advanced Score: " + c.getOverallScore());
		System.out.println("Average: " + c.getOverallScore(80, 90, 70));
		System.out.println("Weighted Average: " + c.getOverallScore(80, 90, 70, true));

		// 6 & 7. Final field & final method
		// c1.competitorID = 200; // Error: cannot change final field
		new CompetitionRules().displayRules();

		// 8 & 11. Upcasting & Downcasting AdvancedCompetitor
		// c.extraTraining(); // Error: c is AnupCompetitor type
		((AdvancedCompetitor) c).extraTraining();

		// 9. Competitor & ArcheryCompetitor upcasting
		Competitor arch = new ArcheryCompetitor(201, new Name("Bina", "Magar"), "Nepal", 88, "Recurve");
		System.out.println("Archery Score: " + arch.getOverallScore());
		// arch.getBowType(); // Error: Competitor doesn't have getBowType()

		// 10 & 12. ArrayList<Competitor> & instanceof downcasting
		ArrayList<Competitor> list = new ArrayList<>();
		list.add(arch);
		list.add(new EsportsCompetitor(202, new Name("Rohan", "Adhikari"), "Nepal", 92, "Valorant"));
		list.add(new ShootingCompetitor(203, new Name("Maya", "Tamang"), "Nepal", 85, "Air Rifle"));

		for (Competitor comp : list) {
			System.out.println(comp.getFullDetails());
			if (comp instanceof ArcheryCompetitor) {
				System.out.println("  Bow: " + ((ArcheryCompetitor) comp).getBowType());
			} else if (comp instanceof EsportsCompetitor) {
				System.out.println("  Game: " + ((EsportsCompetitor) comp).getGamePlayed());
			} else if (comp instanceof ShootingCompetitor) {
				System.out.println("  Weapon: " + ((ShootingCompetitor) comp).getWeaponType());
			}
		}

		// 13. Safe downcast EsportsCompetitor
		Competitor e = new EsportsCompetitor(204, new Name("Suman", "Lama"), "Nepal", 95, "CS2");
		if (e instanceof EsportsCompetitor) {
			System.out.println("Played: " + ((EsportsCompetitor) e).getGamePlayed());
		}

		// 14. ClassCastException handling
		try {
			EsportsCompetitor bad = (EsportsCompetitor) arch;
			System.out.println(bad.getGamePlayed());
		} catch (ClassCastException ex) {
			System.out.println("Error: Cannot cast ArcheryCompetitor to EsportsCompetitor!");
		}
	}
}

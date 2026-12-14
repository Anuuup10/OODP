package Workshop;

public class CompetitionRules {
	public final void displayRules() {
		System.out.println("Official Competition Rules: Play fair, no negative IDs, valid levels only.");
	}
}

class CustomRules extends CompetitionRules {
	// Attempting to override a final method causes a compilation error:
	// "Cannot override the final method from CompetitionRules"
	//
	// @Override
	// public void displayRules() {
	//     System.out.println("My custom rules!");
	// }
}

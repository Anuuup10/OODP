package Workshop;

public class book {
	String title;
	String author;
	int year;
	
	 public book(String title, String author, int year) {
	        this.title = title;
	        this.author = author;
	        this.year = year;
	    }
	 
	@Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + year + "}";
    }
	
	public static void main(String[] args) {
        book book = new book("Java", "James Gosling", 1996);

        System.out.println(book);
		
	}
}

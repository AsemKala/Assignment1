public class Book {
    private int id;
    private static int idGen;
    private String title;
    private String author;
    private int year;
    private boolean available;

    public Book(){
        this.id = idGen;
        idGen++;
        this.available = true;
    }
    public Book(String title, String author, int year){
        this();
        setTitle(title);
        setAuthor(author);
        setYear(year);
    }

    public void setTitle(String title){
        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }
    public void setAuthor(String author){
        if(author == null || author.isEmpty()){
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author;
    }
    public void setYear(int year){
        if(year < 1500 || year > 2025){
            throw new IllegalArgumentException("Year is out of valid range");
        }
        this.year = year;
    }

    public void markAsBorrowed(){

        this.available = false;
    }
    public void markAsReturned(){

        this.available = true;
    }
    public int getId() {

        return id;
    }
    public String getTitle() {

        return title;
    }
    public String getAuthor() {

        return author;
    }
    public int getYear() {
        return year;
    }
    public boolean isAvailable() {
        return available;
    }

    public String toString(){
        return "Id: " + id + "\nTitle: " + title + "\nAuthor: " + author + "\nYear: " + year + "\nAvailable: " + available;
    }
}

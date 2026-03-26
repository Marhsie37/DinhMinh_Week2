public class Book{
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public boolean equals(Object obj){ //object là cha của mọi class, gọi đến một đối tượng obj bất kỳ
        if (this == obj) return true; // this là đối tượng đag gọi đến pthuc equals
        if ( obj == null || getClass() != obj.getClass()) return false; //getClass trả về class của object
        Book book = (Book) obj;
        return Double.compare(book.price, price) == 0 && title.equals(book.title) && author.equals(book.author);
    } //Double.compare(a, b) == 0: so sánh 2 số double có bằng nhau ko
}
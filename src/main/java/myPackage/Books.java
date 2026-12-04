package myPackage;

public class Books {
    private int id;
    private String author;
    private String name;
    private int year;
    private String neworno;
    private String genre;
    private int price;

    public Books(int id, String author, String name, int year, String neworno, String genre, int price) {
        this.id = id;
        this.author = author;
        this.name = name;
        this.year = year;
        this.neworno = neworno;
        this.genre = genre;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getNeworno() {
        return neworno;
    }

    public void setNeworno(String neworno) {
        this.neworno = neworno;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return
                "թիվ=" + id +
                ", հեղինակ='" + author + '\'' +
                ", վերնագիր='" + name + '\'' +
                ", տարի=" + year +
                ", հրատ․='" + neworno + '\'' +
                ", ժանր='" + genre + '\'' +
                ", գին=" + price ;
    }
}

package ensak.tp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "book")
public class Book {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    
    @Column(name = "author_name") // Ancien champ author (String) - optionnel si vous voulez le garder
    private String authorName;
    
    private double price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    @ManyToMany
    @JoinTable(
        name = "book_category",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Category> categories = new ArrayList<>();

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Review> reviews = new ArrayList<>();

    // Constructeurs
    public Book() {}
    
    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }
    
    // Constructeur compatible avec l'ancien code
    public Book(String title, String authorName, double price) {
        this.title = title;
        this.authorName = authorName;
        this.price = price;
    }

    // Getters et Setters
    public Long getId() { 
        return id; 
    }
    
    public String getTitle() { 
        return title; 
    }
    
    public void setTitle(String title) { 
        this.title = title; 
    }
    
    public String getAuthorName() { 
        return authorName; 
    }
    
    public void setAuthorName(String authorName) { 
        this.authorName = authorName; 
    }
    
    public double getPrice() { 
        return price; 
    }
    
    public void setPrice(double price) { 
        this.price = price; 
    }
    
    public Publisher getPublisher() { 
        return publisher; 
    }
    
    public void setPublisher(Publisher publisher) { 
        this.publisher = publisher; 
    }
    
    public Author getAuthor() { 
        return author; 
    }
    
    public void setAuthor(Author author) { 
        this.author = author; 
    }
    
    public List<Category> getCategories() { 
        return categories; 
    }
    
    public void setCategories(List<Category> categories) { 
        this.categories = categories; 
    }
    
    public List<Review> getReviews() { 
        return reviews; 
    }
    
    public void setReviews(List<Review> reviews) { 
        this.reviews = reviews; 
    }
    
    // Méthodes utilitaires
    public void addCategory(Category category) {
        categories.add(category);
        category.getBooks().add(this);
    }
    
    public void removeCategory(Category category) {
        categories.remove(category);
        category.getBooks().remove(this);
    }
    
    public void addReview(Review review) {
        reviews.add(review);
        review.setBook(this);
    }
    
    public void removeReview(Review review) {
        reviews.remove(review);
        review.setBook(null);
    }
    
    // Méthode pour le prix discount
    public double getDiscountedPrice() {
        return price * 0.9; // 10% de réduction
    }
    
    @Override 
    public String toString() { 
        String authorInfo = author != null ? author.getName() : authorName;
        return "Book{id=" + id + 
               ", title='" + title + 
               "', author='" + authorInfo + 
               "', price=" + price + "€}"; 
    }
}
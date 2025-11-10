package ensak.tp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "publisher")
@DiscriminatorValue("PUBLISHER")
public class Publisher extends Person {
    
    @Column(name = "website")
    private String website;
    
    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books = new ArrayList<>();
    
    // Constructeurs
    public Publisher() {
        super();
    }
    
    public Publisher(String name, String country) {
        super(name, country);
    }
    
    public Publisher(String name, String country, String website) {
        super(name, country);
        this.website = website;
    }
    
    // Getters et Setters
    public String getWebsite() { 
        return website; 
    }
    
    public void setWebsite(String website) { 
        this.website = website; 
    }
    
    public List<Book> getBooks() { 
        return books; 
    }
    
    public void setBooks(List<Book> books) { 
        this.books = books; 
    }
    
    // Méthodes utilitaires
    public void addBook(Book book) {
        books.add(book);
        book.setPublisher(this);
    }
    
    public void removeBook(Book book) {
        books.remove(book);
        book.setPublisher(null);
    }
    
    @Override
    public String toString() {
        return "Publisher{id=" + getId() + 
               ", name='" + getName() + 
               "', country='" + getCountry() + 
               "', website='" + website + 
               "', books=" + books.size() + "}";
    }
}
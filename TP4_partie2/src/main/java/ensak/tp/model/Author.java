package ensak.tp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "author")
@DiscriminatorValue("AUTHOR")
public class Author extends Person {
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "biography", length = 1000)
    private String biography;
    
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books = new ArrayList<>();
    
    // Constructeurs
    public Author() {
        super();
    }
    
    public Author(String name, String country) {
        super(name, country);
    }
    
    public Author(String name, String country, String email) {
        super(name, country);
        this.email = email;
    }
    
    public Author(String name, String country, String email, String biography) {
        super(name, country);
        this.email = email;
        this.biography = biography;
    }
    
    // Getters et Setters
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public String getBiography() { 
        return biography; 
    }
    
    public void setBiography(String biography) { 
        this.biography = biography; 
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
        book.setAuthor(this);
    }
    
    public void removeBook(Book book) {
        books.remove(book);
        book.setAuthor(null);
    }
    
    @Override
    public String toString() {
        return "Author{id=" + getId() + 
               ", name='" + getName() + 
               "', country='" + getCountry() + 
               "', email='" + email + 
               "', books=" + books.size() + "}";
    }
}
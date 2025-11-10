package ensak.tp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "review")
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String comment;
    private int rating;

    @ManyToOne(fetch = FetchType.LAZY)
    private Book book;

    public Review() {}
    public Review(String comment, int rating) {
        this.comment = comment;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public String getComment() { return comment; }
    public void setComment(String c) { this.comment = c; }
    public int getRating() { return rating; }
    public void setRating(int r) { this.rating = r; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    @Override public String toString() { return "Review{" + id + ", " + rating + ", '" + comment + "'}"; }
}

package ensak.tp;

import ensak.tp.model.*;
import jakarta.persistence.*;

public class MainPartie1 {
    
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp4PU");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            
            // 1. Création des entités
            System.out.println("=== CRÉATION DES ENTITÉS ===");
            Publisher publisher = new Publisher("Éditions ENI", "France");
            em.persist(publisher);
            
            Category cat1 = new Category("Programmation");
            Category cat2 = new Category("Java");
            em.persist(cat1);
            em.persist(cat2);
            
            Book book = new Book("JPA Avancé", "Jean Dupont", 45.99);
            book.setPublisher(publisher);
            book.addCategory(cat1);
            book.addCategory(cat2);
            em.persist(book);
            
            // 2. Ajout des reviews
            Review review1 = new Review("Excellent livre!", 5);
            Review review2 = new Review("Très instructif", 4);
            book.addReview(review1);
            book.addReview(review2);
            em.persist(review1);
            em.persist(review2);
            
            tx.commit();
            
            // 3. Lecture et affichage
            System.out.println("\n=== LECTURE DU LIVRE AVEC TOUTES SES INFORMATIONS ===");
            Book livreComplet = em.find(Book.class, book.getId());
            afficherLivreComplet(livreComplet);
            
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    
    private static void afficherLivreComplet(Book book) {
        System.out.println("📖 Informations du livre:");
        System.out.println("  Titre: " + book.getTitle());
        System.out.println("  Auteur: " + book.getAuthor());
        System.out.println("  Prix: " + book.getPrice() + "€");
        System.out.println("  Prix discount: " + book.getDiscountedPrice() + "€");
        
        if (book.getPublisher() != null) {
            System.out.println("  Éditeur: " + book.getPublisher().getName());
        }
        
        System.out.println("  Catégories:");
        for (Category cat : book.getCategories()) {
            System.out.println("    - " + cat.getName());
        }
        
        System.out.println("  Avis:");
        for (Review review : book.getReviews()) {
            System.out.println("    - " + review.getComment() + " (Note: " + review.getRating() + "/5)");
        }
    }
}
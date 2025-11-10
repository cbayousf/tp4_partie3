package ensak.tp;

import jakarta.persistence.*;
import java.util.List;

import ensak.tp.model.Book;
import ensak.tp.model.Category;
import ensak.tp.model.Publisher;
import ensak.tp.model.Review;

public class MainPartie2 {
    
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp4PU");
        EntityManager em = emf.createEntityManager();
        
        try {
            // D'ABORD, créer des données de test
            creerDonneesTest(em);
            
            // 1. Livres par catégorie
            System.out.println("=== LIVRES PAR CATÉGORIE 'Programmation' ===");
            List<Book> livresParCategorie = getBooksByCategory(em, "Programmation");
            for (Book book : livresParCategorie) {
                System.out.println("  - " + book.getTitle());
            }
            
            // 2. Livres par éditeur
            System.out.println("\n=== LIVRES PAR ÉDITEUR ===");
            List<Book> livresParEditeur = getBooksByPublisher(em, "Éditions ENI");
            for (Book book : livresParEditeur) {
                System.out.println("  - " + book.getTitle());
            }
            
            // 3. Test suppression avec cascade
            testSuppressionAvecCascade(em);
            
            // 4. Mise à jour du prix
            mettreAJourPrix(em, 1L, 39.99);
            
            // 5. Test chargement EAGER vs LAZY
            testChargementRelations(em);
            
        } finally {
            em.close();
            emf.close();
        }
    }
    
    // Méthode pour créer des données de test
    public static void creerDonneesTest(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            
            // Créer les mêmes données que dans Partie1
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
            
            Review review1 = new Review("Excellent livre!", 5);
            Review review2 = new Review("Très instructif", 4);
            book.addReview(review1);
            book.addReview(review2);
            em.persist(review1);
            em.persist(review2);
            
            tx.commit();
            System.out.println("✅ Données de test créées avec succès!");
            
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // 1. Récupérer tous les livres d'une catégorie
    public static List<Book> getBooksByCategory(EntityManager em, String categoryName) {
        return em.createQuery(
            "SELECT b FROM Book b JOIN b.categories c WHERE c.name = :categoryName", Book.class)
            .setParameter("categoryName", categoryName)
            .getResultList();
    }
    
    // 2. Livres par éditeur spécifique
    public static List<Book> getBooksByPublisher(EntityManager em, String publisherName) {
        return em.createQuery(
            "SELECT b FROM Book b JOIN b.publisher p WHERE p.name = :publisherName", Book.class)
            .setParameter("publisherName", publisherName)
            .getResultList();
    }
    
    // 3. Test suppression avec cascade
    public static void testSuppressionAvecCascade(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            
            Book book = em.find(Book.class, 1L);
            if (book != null) {
                System.out.println("\n=== TEST SUPPRESSION AVEC CASCADE ===");
                System.out.println("Avant suppression - Nombre de reviews: " + book.getReviews().size());
                
                em.remove(book);
                
                tx.commit();
                System.out.println("Livre supprimé avec ses reviews (cascade ALL)");
            } else {
                System.out.println("Livre avec ID 1 non trouvé");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // 4. Mise à jour du prix
    public static void mettreAJourPrix(EntityManager em, Long bookId, double nouveauPrix) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            
            Book book = em.find(Book.class, bookId);
            if (book != null) {
                book.setPrice(nouveauPrix);
                System.out.println("\n=== MISE À JOUR PRIX ===");
                System.out.println("Prix mis à jour: " + book.getTitle() + " -> " + nouveauPrix + "€");
                tx.commit();
            } else {
                System.out.println("Livre avec ID " + bookId + " non trouvé pour la mise à jour");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // 5. Test chargement EAGER vs LAZY
    public static void testChargementRelations(EntityManager em) {
        System.out.println("\n=== TEST CHARGEMENT LAZY ===");
        
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            
            // Créer un nouveau livre pour le test
            Book nouveauLivre = new Book("Test Lazy Loading", "Test Auteur", 25.0);
            em.persist(nouveauLivre);
            tx.commit();
            
            // Maintenant tester le chargement LAZY
            Book book = em.find(Book.class, nouveauLivre.getId());
            if (book != null) {
                System.out.println("Book chargé: " + book.getTitle());
                
                // Les reviews ne sont pas chargées jusqu'à ce qu'on y accède (LAZY)
                System.out.println("Accès aux reviews (chargement LAZY):");
                System.out.println("Nombre de reviews: " + book.getReviews().size());
            }
            
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
}
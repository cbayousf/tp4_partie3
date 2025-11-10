package ensak.tp;

import ensak.tp.model.*;
import jakarta.persistence.*;
import java.util.List;

public class MainTestHeritage {
    
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp4PU");
        EntityManager em = emf.createEntityManager();
        
        try {
            // 1. Créer des données avec héritage
            creerDonneesAvecHeritage(em);
            
            // 2. Tester les requêtes polymorphiques
            testerRequetesPolymorphiques(em);
            
            // 3. Afficher la structure des tables
            afficherStructureTables();
            
        } finally {
            em.close();
            emf.close();
        }
    }
    
    private static void creerDonneesAvecHeritage(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        System.out.println("=== CRÉATION DES DONNÉES AVEC HÉRITAGE ===\n");
        
        // Créer des auteurs
        Author author1 = new Author("Jean Dupont", "France", "jean.dupont@email.com");
        author1.setBiography("Expert en programmation Java avec 15 ans d'expérience");
        
        Author author2 = new Author("Marie Martin", "Belgique", "marie.martin@email.com");
        author2.setBiography("Spécialiste en architecture logicielle");
        
        em.persist(author1);
        em.persist(author2);
        
        // Créer des éditeurs
        Publisher publisher1 = new Publisher("Éditions ENI", "France", "www.editions-eni.fr");
        Publisher publisher2 = new Publisher("O'Reilly Media", "USA", "www.oreilly.com");
        
        em.persist(publisher1);
        em.persist(publisher2);
        
        // Créer des catégories
        Category catJava = new Category("Java");
        Category catProgrammation = new Category("Programmation");
        Category catArchitecture = new Category("Architecture");
        
        em.persist(catJava);
        em.persist(catProgrammation);
        em.persist(catArchitecture);
        
        // Créer des livres avec auteurs et éditeurs
        Book book1 = new Book("JPA Avancé", 45.99);
        book1.setAuthor(author1);
        book1.setPublisher(publisher1);
        book1.addCategory(catJava);
        book1.addCategory(catProgrammation);
        em.persist(book1);
        
        Book book2 = new Book("Architecture Microservices", 55.99);
        book2.setAuthor(author2);
        book2.setPublisher(publisher2);
        book2.addCategory(catArchitecture);
        book2.addCategory(catProgrammation);
        em.persist(book2);
        
        Book book3 = new Book("Spring Boot en Action", 39.99);
        book3.setAuthor(author1);
        book3.setPublisher(publisher1);
        book3.addCategory(catJava);
        em.persist(book3);
        
        // Ajouter des reviews
        Review review1 = new Review("Excellent livre sur JPA!", 5);
        book1.addReview(review1);
        em.persist(review1);
        
        Review review2 = new Review("Très complet sur les microservices", 5);
        book2.addReview(review2);
        em.persist(review2);
        
        tx.commit();
        System.out.println("✅ Données créées avec succès!\n");
    }
    
    private static void testerRequetesPolymorphiques(EntityManager em) {
        System.out.println("=== REQUÊTES POLYMORPHIQUES ===\n");
        
        // 1. Récupérer toutes les personnes (polymorphique)
        System.out.println("1. Toutes les personnes (Person):");
        List<Person> persons = em.createQuery("SELECT p FROM Person p", Person.class)
            .getResultList();
        for (Person p : persons) {
            System.out.println("  - " + p.getClass().getSimpleName() + ": " + p.getName() + " (" + p.getCountry() + ")");
        }
        
        // 2. Récupérer uniquement les auteurs
        System.out.println("\n2. Uniquement les auteurs:");
        List<Author> authors = em.createQuery("SELECT a FROM Author a", Author.class)
            .getResultList();
        for (Author a : authors) {
            System.out.println("  - " + a.getName() + " - Email: " + a.getEmail());
            System.out.println("    Livres écrits: " + a.getBooks().size());
        }
        
        // 3. Récupérer uniquement les éditeurs
        System.out.println("\n3. Uniquement les éditeurs:");
        List<Publisher> publishers = em.createQuery("SELECT p FROM Publisher p", Publisher.class)
            .getResultList();
        for (Publisher p : publishers) {
            System.out.println("  - " + p.getName() + " - Website: " + p.getWebsite());
            System.out.println("    Livres publiés: " + p.getBooks().size());
        }
        
        // 4. Livres avec leurs auteurs et éditeurs
        System.out.println("\n4. Livres avec auteurs et éditeurs:");
        List<Book> books = em.createQuery(
            "SELECT DISTINCT b FROM Book b LEFT JOIN FETCH b.author LEFT JOIN FETCH b.publisher", 
            Book.class
        ).getResultList();
        
        for (Book b : books) {
            System.out.println("  📖 " + b.getTitle() + " - " + b.getPrice() + "€");
            if (b.getAuthor() != null) {
                System.out.println("     ✍️ Auteur: " + b.getAuthor().getName() + " (" + b.getAuthor().getCountry() + ")");
            }
            if (b.getPublisher() != null) {
                System.out.println("     🏢 Éditeur: " + b.getPublisher().getName());
            }
        }
        
        // 5. Statistiques par pays
        System.out.println("\n5. Statistiques des personnes par pays:");
        List<Object[]> stats = em.createQuery(
            "SELECT p.country, COUNT(p), TYPE(p) FROM Person p GROUP BY p.country, TYPE(p)", 
            Object[].class
        ).getResultList();
        
        for (Object[] stat : stats) {
            System.out.println("  - " + stat[0] + ": " + stat[1] + " " + stat[2]);
        }
    }
    
    private static void afficherStructureTables() {
        System.out.println("\n=== STRUCTURE DES TABLES CRÉÉES ===\n");
        System.out.println("📊 Stratégie d'héritage: JOINED (une table par classe)");
        System.out.println("\nTables créées:");
        System.out.println("  1. PERSON (table parente)");
        System.out.println("     - id (PK)");
        System.out.println("     - name");
        System.out.println("     - country");
        System.out.println("     - person_type (discriminateur)");
        System.out.println("\n  2. PUBLISHER (table enfant, jointure avec PERSON)");
        System.out.println("     - id (PK, FK vers PERSON)");
        System.out.println("     - website");
        System.out.println("\n  3. AUTHOR (table enfant, jointure avec PERSON)");
        System.out.println("     - id (PK, FK vers PERSON)");
        System.out.println("     - email");
        System.out.println("     - biography");
        System.out.println("\n  4. BOOK");
        System.out.println("     - id (PK)");
        System.out.println("     - title");
        System.out.println("     - price");
        System.out.println("     - author_name (ancien champ String - optionnel)");
        System.out.println("     - publisher_id (FK vers PUBLISHER)");
        System.out.println("     - author_id (FK vers AUTHOR)");
        System.out.println("\n  5. CATEGORY, REVIEW, BOOK_CATEGORY (inchangées)");
        
        System.out.println("\n💡 Avantages de la stratégie JOINED:");
        System.out.println("  ✓ Normalisation des données (pas de colonnes NULL)");
        System.out.println("  ✓ Intégrité référentielle forte");
        System.out.println("  ✓ Requêtes polymorphiques efficaces");
        System.out.println("  ✓ Facile à maintenir et étendre");
    }
}
package ensak.tp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "person")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "person_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Person {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String country;
    
    // Constructeurs
    public Person() {}
    
    public Person(String name, String country) {
        this.name = name;
        this.country = country;
    }
    
    // Getters et Setters
    public Long getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getCountry() { 
        return country; 
    }
    
    public void setCountry(String country) { 
        this.country = country; 
    }
    
    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', country='" + country + "'}";
    }
}
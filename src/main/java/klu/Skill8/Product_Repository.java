package klu.Skill8;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface Product_Repository extends JpaRepository<Product, Long> {

    // Derived queries
    List<Product> findByCategory(String category);
    
    List<Product> findByPriceBetween(double min, double max);

    // JPQL queries using @Query
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortProductsByPrice();

    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> fetchProductsAbovePrice(double price);

    @Query("SELECT p FROM Product p WHERE p.category = ?1")
    List<Product> fetchByCategory(String category);

}

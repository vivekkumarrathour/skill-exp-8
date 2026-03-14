package klu.Skill8;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class Product_Service {

    private final Product_Repository pr;

    public Product_Service(Product_Repository product_rep) {
        this.pr = product_rep;
    }

    // Methods using derived queries
    public List<Product> getProductsByCategory(String category) {
        // Alternatively, this can use pr.fetchByCategory(category)
        return pr.findByCategory(category);
    }

    public List<Product> getProductsByPriceBetween(double min, double max) {
        return pr.findByPriceBetween(min, max);
    }

    // Methods using JPQL @Query
    public List<Product> getProductsSortedByPrice() {
        return pr.sortProductsByPrice();
    }

    public List<Product> getProductsAbovePrice(double price) {
        return pr.fetchProductsAbovePrice(price);
    }
    
    // JPQL query mapped method
    public List<Product> fetchProductsByCategory(String category) {
        return pr.fetchByCategory(category);
    }
    
    // Add product for testing conveniences
    public Product addProduct(Product product) {
        return pr.save(product);
    }
}

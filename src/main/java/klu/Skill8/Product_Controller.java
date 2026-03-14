package klu.Skill8;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class Product_Controller {

    private final Product_Service ps;

    public Product_Controller(Product_Service product_ser) {
        this.ps = product_ser;
    }
    
    // Expose add product endpoint to allow adding sample data easily
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return ps.addProduct(product);
    }

    // GET /products/category/{category}
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return ps.fetchProductsByCategory(category);
    }

    // GET /products/filter?min=&max=
    @GetMapping("/filter")
    public List<Product> filterProducts(@RequestParam double min, @RequestParam double max) {
        return ps.getProductsByPriceBetween(min, max);
    }

    // GET /products/sorted
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return ps.getProductsSortedByPrice();
    }

    // GET /products/expensive/{price}
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return ps.getProductsAbovePrice(price);
    }

}

package auca.ac.rw.question4_ecommerce_api.controller;

import auca.ac.rw.question4_ecommerce_api.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    // Initialize with sample data matching the test guide
    public ProductController() {
        products.add(new Product(nextId++, "iPhone 15 Pro", "Latest Apple smartphone with A17 chip", 999.99, "Electronics", 50, "Apple"));
        products.add(new Product(nextId++, "Samsung Galaxy S24", "Premium Android smartphone", 849.99, "Electronics", 30, "Samsung"));
        products.add(new Product(nextId++, "MacBook Pro 16", "High-performance laptop for professionals", 2499.99, "Computers", 15, "Apple"));
        products.add(new Product(nextId++, "Dell XPS 15", "Premium Windows laptop", 1899.99, "Computers", 20, "Dell"));
        products.add(new Product(nextId++, "Sony WH-1000XM5", "Noise-cancelling wireless headphones", 399.99, "Audio", 100, "Sony"));
        products.add(new Product(nextId++, "AirPods Pro", "Apple wireless earbuds with ANC", 249.99, "Audio", 75, "Apple"));
        products.add(new Product(nextId++, "Nike Air Max", "Comfortable running shoes", 129.99, "Footwear", 200, "Nike"));
        products.add(new Product(nextId++, "Adidas Ultraboost", "Premium running shoes", 180.99, "Footwear", 150, "Adidas"));
        products.add(new Product(nextId++, "Levi's 501 Jeans", "Classic denim jeans", 69.99, "Clothing", 0, "Levi's"));
        products.add(new Product(nextId++, "North Face Jacket", "Weatherproof outdoor jacket", 299.99, "Clothing", 40, "The North Face"));
    }

    // GET all products
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // GET product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return products.stream()
                .filter(product -> product.getProductId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // GET products by category
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    // GET products by brand - THIS WAS MISSING!
    @GetMapping("/brand/{brand}")
    public List<Product> getProductsByBrand(@PathVariable String brand) {
        return products.stream()
                .filter(product -> product.getBrand().equalsIgnoreCase(brand))
                .toList();
    }

    // Search products by keyword - THIS WAS MISSING!
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String keyword) {
        return products.stream()
                .filter(product -> 
                    product.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    product.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    // GET products by price range - THIS WAS MISSING!
    @GetMapping("/price-range")
    public List<Product> getProductsByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        return products.stream()
                .filter(product -> product.getPrice() >= min && product.getPrice() <= max)
                .toList();
    }

    // GET products in stock
    @GetMapping("/in-stock")
    public List<Product> getProductsInStock() {
        return products.stream()
                .filter(product -> product.getStockQuantity() > 0)
                .toList();
    }

    // POST - Create new product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        product.setProductId(nextId++);
        products.add(product);
        return product;
    }

    // PUT - Update product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(id)) {
                updatedProduct.setProductId(id);
                products.set(i, updatedProduct);
                return updatedProduct;
            }
        }
        return null;
    }
// PATCH - Update stock quantity - THIS WAS MISSING!
@PatchMapping("/{id}/stock")
public Product updateStock(@PathVariable Long id, @RequestParam Integer quantity) {
    for (Product product : products) {
        if (product.getProductId().equals(id)) {
            product.setStockQuantity(quantity);
            return product;
        }
    }
    return null;
}

    // DELETE product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        products.removeIf(product -> product.getProductId().equals(id));
        return "Product deleted successfully";
    }
}
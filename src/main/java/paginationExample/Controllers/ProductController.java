package paginationExample.Controllers;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import paginationExample.Entites.Product;
import paginationExample.Response.ProductResponse;
import paginationExample.Services.ProductService;

@RestController
public class ProductController {

	@Autowired
	public ProductService productService;

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/getProducts")
    public ResponseEntity<Page<Product>> getAllProducts(@RequestParam(defaultValue = "0") int pageNo,@RequestParam(defaultValue = "10") int pageSize) {
		Page<Product> response = productService.getAllProducts(pageNo, pageSize);
        return ResponseEntity.ok(response);
    }

	@GetMapping("/productsWithPage")
    public ResponseEntity<Page<Product>> getAllProductsWithPage(@RequestParam(defaultValue = "0") int pageNo,  @RequestParam(defaultValue = "5") int pageSize) {
		Page<Product> response = productService.getAllProductWithPage(pageSize, pageNo);
        return ResponseEntity.ok(response);
    }

	@GetMapping("/getProductsWithCustomeQuery")
	public ResponseEntity<ProductResponse> getProductsWithCustomQuery(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "10")int size){
		ProductResponse productResponse = productService.getProductWithCustomQuery(size, page);
		return ResponseEntity.ok(productResponse);
	}
	
	@GetMapping("/products/{productId}")
	public ResponseEntity<?> getByProductId(@PathVariable Long productId) {
		Optional<Product> optionalProduct = productService.getProductById(productId);
		if (optionalProduct.isPresent())
			return new ResponseEntity<Product>(optionalProduct.get(), HttpStatus.OK);
		else
			return new ResponseEntity<String>("Product Id Not Found :", HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/products")
	public ResponseEntity<Product> createProduct(@RequestBody Product product){
		product = productService.createProduct(product);
		return new ResponseEntity<Product>(product, HttpStatus.CREATED);
	}
}

package paginationExample.Services;

import java.util.Optional;
import org.springframework.data.domain.Page;
import paginationExample.Entites.Product;
import paginationExample.Response.ProductResponse;

public interface ProductService {

	
	public Page<Product> getAllProducts(int pageNo, int pageSize);
	public Page<Product> getAllProductWithPage(int pageSize, int pageNo);
	public ProductResponse getProductWithCustomQuery(int pageSize, int pageNo);
	public Product createProduct(Product product);
	public Optional<Product> getProductById(Long productId);

}

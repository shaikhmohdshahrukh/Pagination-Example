package paginationExample.ImplService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import paginationExample.Daos.ProductDao;
import paginationExample.Entites.Product;
import paginationExample.Response.ProductResponse;
import paginationExample.Services.ProductService;

@Service
public class ProductImplService implements ProductService{

	@Autowired
	public ProductDao productDao;

	@Override
	public Product createProduct(Product product) {
		// TODO Auto-generated method stub
		return productDao.save(product);
	}
	@Override
	public Optional<Product> getProductById(Long productId) {
		// TODO Auto-generated method stub
		return productDao.findById(productId);
	}

    public Page<Product> getAllProducts(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);	
        return productDao.findAll(pageable);
    }

	@Override
	public Page<Product> getAllProductWithPage(int pageSize, int pageNo) {
		// TODO Auto-generated method stub
		  Pageable pageable = PageRequest.of(pageNo, pageSize);	
	        return productDao.getAllProductsPage(pageable);
	}
	@Override
	public ProductResponse getProductWithCustomQuery(int pageSize, int pageNo) {
		// TODO Auto-generated method stub
		int offSet = pageNo * pageSize;
		List<Product> products = productDao.getProductWithCustomQuery(pageSize, offSet);
		Long totalCount = productDao.getTotalCount();
		return new ProductResponse(products, totalCount);
	}	
}

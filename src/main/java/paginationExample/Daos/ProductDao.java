package paginationExample.Daos;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import paginationExample.Entites.Product;

@Repository
public interface ProductDao extends JpaRepository<Product, Long>, PagingAndSortingRepository<Product, Long> {

	@Query(value = "Select * from product where product_id < 4", countName = "Select COUNT(*) from product where product_id < 4", nativeQuery = true)
	Page<Product> getAllProductsPage(Pageable pageable);

	@Query(value = "Select * from product LIMIT :limit OFFSET :offSet", nativeQuery = true)
	List<Product> getProductWithCustomQuery(@Param("limit") int limit, @Param("offSet") int offSet);

	@Query(value = "Select COUNT(*) from product", nativeQuery = true)
	Long getTotalCount();
	
}

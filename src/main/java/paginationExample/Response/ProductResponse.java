package paginationExample.Response;

import java.util.List;

import paginationExample.Entites.Product;

public class ProductResponse {

	private List<Product> content;
	
	private Long totalCount;

	public ProductResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductResponse(List<Product> content, Long totalCount) {
		super();
		this.content = content;
		this.totalCount = totalCount;
	}

	public List<Product> getContent() {
		return content;
	}

	public void setContent(List<Product> content) {
		this.content = content;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

	@Override
	public String toString() {
		return "ProductResponse [content=" + content + ", totalCount=" + totalCount + "]";
	}
	
	
}

package com.dhanraj.serviceImplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dhanraj.DTO.ProductRequestDTO;
import com.dhanraj.DTO.ProductResponseDTO;
import com.dhanraj.model.Product;
import com.dhanraj.repository.ProductRepository;
import com.dhanraj.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService{
	
	
	private final ProductRepository productRepository;

	@Override
	public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO) {
		
		Product product = new Product();
		product.setName(productRequestDTO.getName());
		product.setDescription(productRequestDTO.getDescription());
		product.setPrice(productRequestDTO.getPrice());
		
		Product saveProduct = this.productRepository.save(product);
		 
		return mapToDTO(saveProduct);
	}

	@Override
	public List<ProductResponseDTO> getAllProducts() {
		
		List<ProductResponseDTO> allProducts = this.productRepository.findAll()
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());
		
		return allProducts;
	}

	
	@Override
	public ProductResponseDTO getProductById(Long productId) {
		
		Product product = this.productRepository.findById(productId)
				.orElseThrow(() -> new RuntimeException("Not Found..."));
		
		return mapToDTO(product);
	}

	
	@Override
	public ProductResponseDTO updateProduct(Long productId, ProductRequestDTO dto) {
		
		if(! this.productRepository.findById(productId).isPresent())
			throw new RuntimeException("Record not found");
		
		Product product = new Product();
		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		
		Product updateProduct = this.productRepository.save(product);
		
		return mapToDTO(updateProduct);
	}

	@Override
	public String deleteProductById(Long productId) {
		
		this.productRepository.deleteById(productId);
		
		return "Deleted...";
	}
	
	
	private ProductResponseDTO mapToDTO(Product dto) {
		
		ProductResponseDTO product = new ProductResponseDTO();
		product.setId(dto.getId());
		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		
		return product;
	}
	
	

}

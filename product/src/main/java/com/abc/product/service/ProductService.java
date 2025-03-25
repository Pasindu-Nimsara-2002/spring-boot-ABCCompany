package com.abc.product.service;

import com.abc.product.dto.ProductDTO;
import com.abc.product.model.Product;
import com.abc.product.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<ProductDTO> getAllProducts() {
        List<Product> productsList = productRepo.findAll();
        return modelMapper.map(productsList, new TypeToken<List<ProductDTO>>(){}.getType());
    }

    public ProductDTO saveProduct(ProductDTO productDTO) {
        productRepo.save(modelMapper.map(productDTO, Product.class));
        return productDTO;
    }

    public ProductDTO updateProduct(ProductDTO productDTO) {
        productRepo.save(modelMapper.map(productDTO, Product.class));
        return productDTO;
    }

    public String deleteProduct(Integer id) {
//        productRepo.delete(modelMapper.map(productDTO, Product.class));
        productRepo.deleteById(id);
        return "Product has been deleted";
    }

    public ProductDTO getProductById(Integer id) {
        Product product = productRepo.getProductById(id);
        return modelMapper.map(product, ProductDTO.class);
    }
}

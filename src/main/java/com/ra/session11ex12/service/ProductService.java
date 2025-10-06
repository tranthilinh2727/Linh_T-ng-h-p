package com.ra.session11ex12.service;

import com.ra.session11ex12.model.entity.Product;
import com.ra.session11ex12.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CloudinaryService cloudinaryService;
    @Transactional
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    @Transactional
    public Product findById(Long id) {
        return productRepository.findById(id);
    }
    @Transactional
    public Product save(Product product, MultipartFile file) {
        if(file != null&&!file.isEmpty()) {
            String imageurl=cloudinaryService.upload(file);
            product.setImage(imageurl);
        }
        productRepository.save(product);
        return product;
    }
    @Transactional
    public void deleteProduct(Long id) {
        productRepository.delete(id);
    }
}

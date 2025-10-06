package com.ra.session11ex12.Controller;

import com.ra.session11ex12.model.entity.Product;
import com.ra.session11ex12.model.entity.UserLogin;
import com.ra.session11ex12.repository.ProductRepository;
import com.ra.session11ex12.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sun.jvm.hotspot.debugger.Page;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepository productRepository;

    // Danh sách sản phẩm
    @GetMapping
    public String listProducts(Model model) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }
        model.addAttribute("products", productService.getAllProducts());
        return "product/list";
    }

    // 🚀 Hiển thị form thêm sản phẩm
    @GetMapping("/add")
    public String showAddForm(Model model) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }
        model.addAttribute("product", new Product());
        return "product/addProduct";
    }

    // 🚀 Xử lý thêm sản phẩm
    @PostMapping("/add")
    public String addProduct(@ModelAttribute("product") Product product,
                             @RequestParam("file") MultipartFile file,
                             Model model) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }

        // Validate dữ liệu
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            model.addAttribute("error", "Tên sản phẩm không được để trống");
            return "product/addProduct";
        }
        if (product.getPrice() <= 0) {
            model.addAttribute("error", "Giá phải lớn hơn 0");
            return "product/addProduct";
        }
        if (product.getStock() < 0) {
            model.addAttribute("error", "Số lượng không hợp lệ");
            return "product/addProduct";
        }

        productService.save(product, file);
        return "redirect:/products";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }
        Product product=productService.findById(id);
        if (product == null) {
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        return "product/editProduct";
    }
    //Xử lý cập nhật sản phẩm
    @PostMapping("/edit/{id}")
    public String editProduct(@ModelAttribute("product") Product product,
                              @PathVariable("id") Long id,
                              @RequestParam("file")MultipartFile file,
                              Model model) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }
        Product existing = productService.findById(id);
        if (existing == null) {
            return "redirect:/products";
        }
        if(file == null||file.isEmpty()) {
            product.setImage(existing.getImage());
        }
        // Validate dữ liệu
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            model.addAttribute("error", "Tên sản phẩm không được để trống");
            return "product/editProduct";
        }
        if (product.getPrice() <= 0) {
            model.addAttribute("error", "Giá phải lớn hơn 0");
            return "product/editProduct";
        }
        if (product.getStock() < 0) {
            model.addAttribute("error", "Số lượng không hợp lệ");
            return "product/editProduct";
        }
        product.setId(id);
        productService.save(product, file);
        return "redirect:/products";
    }
    // 🚀 Xử lý xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        if (UserLogin.user == null) {
            return "redirect:/login";
        }

        Product product = productService.findById(id);
        if (product != null) {
            productService.deleteProduct(id);
        }

        return "redirect:/products";
    }

}

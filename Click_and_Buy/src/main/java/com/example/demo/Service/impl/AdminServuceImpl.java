package com.example.demo.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Service.AdminService;
import com.example.demo.dto.ProductDto;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.util.CloudinaryHelper;

import jakarta.servlet.http.HttpSession;

@Service
public class AdminServuceImpl implements AdminService {
	@Autowired
	ProductRepository productRepository;

	@Autowired
	CloudinaryHelper cloudinaryHelper;
	
	@Override
	public String addProduct(ProductDto productDto, BindingResult result, HttpSession session) {
		if (productDto.getImage().isEmpty())
			result.rejectValue("image", "error.image", "* Image is Required");
		if (productRepository.existsByName(productDto.getName()))
			result.rejectValue("name", "error.name", "* Product Already Exists");

		if (result.hasErrors())
			return "add-product.html";
		else {
			Product product = new Product(null, productDto.getName(), productDto.getPrice(), productDto.getStock(),
					productDto.getDescription(), cloudinaryHelper.saveToCloudinary(productDto.getImage()),
					productDto.getCategory(), null);
			productRepository.save(product);
			session.setAttribute("success", "Product Added Succes");
			return "redirect:/";
		}
		
	}

	@Override
	public String deleteProduct(Long id, HttpSession session) {
		productRepository.deleteById(id);
		session.setAttribute("success", "Product Deleted Success");
		return "redirect:/";
		
	}

	@Override
	public String editProduct(Long id, ModelMap map) {
		Product product = productRepository.findById(id).orElseThrow();
		map.put("product", product);
		return "edit.html";
	}

	@Override
	public String updateProduct(Product product, MultipartFile image, HttpSession session) {
		if (image.isEmpty())
			product.setImageLink(productRepository.findById(product.getId()).get().getImageLink());
		else
			product.setImageLink(cloudinaryHelper.saveToCloudinary(image));
		productRepository.save(product);
		session.setAttribute("success", "Product Updated Success");
		return "redirect:/";
	}
	}



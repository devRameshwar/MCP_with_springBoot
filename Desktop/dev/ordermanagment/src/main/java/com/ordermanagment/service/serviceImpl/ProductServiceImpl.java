package com.ordermanagment.service.serviceImpl;

import com.ordermanagment.dto.RestRequest;
import com.ordermanagment.model.Product;

import java.util.List;

public interface ProductServiceImpl {

    String addToCartProduct(RestRequest<Product> request);

    String deleteToCart(String productName);

    List<Product> getAllProductInCart();

    String getTotalPrice();

    String getProductPrice(String product);

    List<Product> findProductByCategory(String category);
}

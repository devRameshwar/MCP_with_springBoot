package com.ordermanagment.tool;

import com.ordermanagment.dto.RestRequest;
import com.ordermanagment.model.Product;
import com.ordermanagment.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProductAiToolService {


    private static final Logger _LOGGER=LoggerFactory.getLogger(ProductAiToolService.class);

    @Autowired
    private ProductService productService;

    @Tool(name = "ping", description = "Simple tool to verify tool registration")
    public String ping() {
        return "Tool is active";
    }


    @Tool(name = "getAllProductInCart", description = "Retrieve all product in cart")
    public String getAllProductInCart(){
        return productService.getAllProductInCart().toString();
    }

    @Tool(name = "addToCartProduct", description = "Add a product to the shopping cart. If the product already exists, it updates the quantity.")
    public String addToCartProduct(@ToolParam(required = true, description = "Add Products details like name, price, quantity, category") RestRequest<Product> product){
        _LOGGER.info("add cart tool called : product --->"+product.getProduct());
        return productService.addToCartProduct(product);
    }

    @Tool(name = "deleteToCart", description = "delete product by its name")
    public String deleteToCart(@ToolParam(required = true, description = "delete Product by its productName") String productName){
        return productService.deleteToCart(productName);
    }

    @Tool(name="getTotalPrice", description = "get total price product added in your card")
    public String getTotalPrice(){
        return productService.getTotalPrice();
    }

    @Tool(name="findProductByCategory", description = "Find product in my cart its category")
    public List<Product> findProductByCategory(@ToolParam(required = true, description = "find product in my cart its category") String category){
        return productService.findProductByCategory(category);
    }

    @Tool(name = "getProductPrice", description = "get product price added in your cart")
    public String getProductPrice(String productName){
        return productService.getProductPrice(productName);
    }

}

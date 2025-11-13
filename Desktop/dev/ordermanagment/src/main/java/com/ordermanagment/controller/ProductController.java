package com.ordermanagment.controller;

import com.ordermanagment.dto.RestRequest;
import com.ordermanagment.model.Product;
import com.ordermanagment.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    public ProductService productService;

    private static final Logger _LOGGER= LoggerFactory.getLogger(ProductController.class);

    @RequestMapping(path = "/addToCart", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<String> addToCartProduct(@RequestBody RestRequest<Product> product){
        _LOGGER.info("************ Product in controller"+product.getProduct());

        return ResponseEntity.ok(productService.addToCartProduct(product));
    }
    @RequestMapping(path = "/wish", method = RequestMethod.GET)
    @ResponseBody
    public String wish(){
        return "Welcome";
    }


}

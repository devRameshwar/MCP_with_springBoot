package com.ordermanagment.service;

import com.ordermanagment.constant.ExceptionMassage;
import com.ordermanagment.dto.RestRequest;
import com.ordermanagment.exception.ProductNotFoundException;
import com.ordermanagment.model.Product;
import com.ordermanagment.repository.ProductRepository;
import com.ordermanagment.service.serviceImpl.ProductServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProductService implements ProductServiceImpl {
    @Autowired
    public ProductRepository repository;

    private static final Logger _LOGGER= LoggerFactory.getLogger(ProductService.class);


    @Override
    public String addToCartProduct(RestRequest<Product> request) {
        Product incomingProduct = request.getProduct();
        String productName = incomingProduct.getProductName();

        Optional<Product> productByName = repository.findByName(productName);

        if (productByName.isPresent()) {
            Product existingProduct = productByName.get();
            int updatedQuantity = Integer.parseInt(existingProduct.getQuantity()) + Integer.parseInt(incomingProduct.getQuantity());
            existingProduct.setQuantity(String.valueOf(updatedQuantity));

            repository.save(existingProduct);

            _LOGGER.info("Updated quantity for product '{}': new quantity = {}", productName, updatedQuantity);
            return productName + " (" + incomingProduct.getQuantity() + ") added to your cart";
        } else {
            Product newProduct = Product.builder()
                    .productId(incomingProduct.getProductId())
                    .productName(productName)
                    .price(incomingProduct.getPrice())
                    .quantity(incomingProduct.getQuantity())
                    .category(incomingProduct.getCategory())
                    .deleted(false)
                    .build();

            repository.save(newProduct);

            _LOGGER.info("New product added to cart: {}", newProduct);
            return incomingProduct.getQuantity() + " × " + productName + " added to your cart";
        }
    }


    @Override
    public String deleteToCart(String productName) {
        Product product = repository.findByName(productName).orElseThrow(() -> new ProductNotFoundException(ExceptionMassage.PRODUCT_NOT_FOUND));
        //todo: set deleted true
        product.setDeleted(true);
        repository.save(product);
        return product.getProductName()+" deleted in your cart";
    }

    @Override
    public List<Product> getAllProductInCart() {
       return repository.allProduct();
    }

    @Override
    public String getTotalPrice() {
        Double totalPrice=0.0;
        for (Product product : repository.findAll()) {
            double price = Double.parseDouble(String.valueOf(product.getPrice()));
            totalPrice=price+totalPrice;
        }

        return "Total price is "+totalPrice;
    }

    @Override
    public String getProductPrice(String product) {
        Product productByName = repository.findByName(product).orElseThrow(() -> new ProductNotFoundException(ExceptionMassage.PRODUCT_NOT_FOUND));
        double productPrice = Double.parseDouble(productByName.getPrice()) * Double.parseDouble(productByName.getQuantity());
        return "Total price "+product+" "+productPrice;
    }

    @Override
    public List<Product> findProductByCategory(String category) {
        return repository.findProductByCategory(category);

    }

    public static void main(String[] args) {
        new ProductService().test();
    }
    private void test(){
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 6, 6, 5);
        //Integer sum = integers.stream().gather(Gatherers.fold(() -> 0, Integer::sum)).findFirst().orElse(0);
        System.out.println();
    }


}

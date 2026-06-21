package com.projects.flipkart.Controllers;

import com.projects.flipkart.CustomExceptions.ApiException;
import com.projects.flipkart.Entity.Product;
import com.projects.flipkart.Services.ProductService;
import io.springmcp.annotation.McpExpose;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

//    -----------------------Database Mapping-----------------------
@McpExpose(
        name = "search_products",
        description = "Search and retrieve all products available in the product catalog."
)
@GetMapping("/db")
public List<Product> getAllProductsfromDB() throws ApiException {
    return productService.getAllProductsFromDB();
}

    @McpExpose(
            name = "create_product",
            description = "Create a new product in the product catalog."
    )
    @PostMapping("/db")
    public Product addProductToDB(@RequestBody Product product) throws ApiException {
        return productService.addProductToDB(product);
    }

    @McpExpose(
            name = "get_product_details",
            description = "Retrieve detailed information about a specific product using its product ID."
    )
    @GetMapping("/db/{id}")
    public Product getProductByIdFromDB(@PathVariable Integer id) throws ApiException {
        return productService.getProductByIdFromDB(id);
    }

    @McpExpose(
            name = "update_product",
            description = "Update an existing product in the catalog using its product ID."
    )
    @PutMapping("/db/{id}")
    public Product updateProductInDB(@PathVariable Integer id, @RequestBody Product product) throws ApiException {
        return productService.updateProductInDB(id, product);
    }

    @McpExpose(
            name = "remove_product",
            description = "Remove a product from the catalog using its product ID."
    )
    @DeleteMapping("/db/{id}")
    public void deleteProductFromDB(@PathVariable Integer id) throws ApiException {
        productService.deleteProductFromDB(id);
    }
}

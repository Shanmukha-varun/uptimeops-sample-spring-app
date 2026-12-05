
package com.uptimeops.sample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    public record Product(
        int id,
        String name,
        String category,
        int price,
        String description,
        String icon
    ) {}

    private final List<Product> products = List.of(
        new Product(
            1, "Wireless Headphones", "Audio", 1499,
            "Premium sound with wireless connectivity.",
            "headphones"
        ),
        new Product(
            2, "Mechanical Keyboard", "Accessories", 2499,
            "Responsive keys with a comfortable typing experience.",
            "keyboard"
        ),
        new Product(
            3, "Smartwatch", "Wearables", 3999,
            "Track your activity and stay connected.",
            "watch"
        ),
        new Product(
            4, "Wireless Mouse", "Accessories", 799,
            "Compact and precise wireless mouse.",
            "mouse"
        ),
        new Product(
            5, "Bluetooth Speaker", "Audio", 1999,
            "Portable speaker with powerful sound.",
            "speaker"
        ),
        new Product(
            6, "HD Webcam", "Accessories", 1799,
            "High-definition video for meetings and streaming.",
            "webcam"
        )
    );

    @GetMapping
    public List<Product> getProducts() {
        return products;
    }
}

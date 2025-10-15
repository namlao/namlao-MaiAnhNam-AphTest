package com.man.product_service.entity;

import java.util.List;
import java.util.UUID;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Product {
	private UUID id;
    private String thumb;
    private String prodName;
    private String shortDesc;
    private String description;
    private String specification;
    private String sku;
    private String dataSheet;
    private List<String> media;
}

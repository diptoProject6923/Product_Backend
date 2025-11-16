package com.dipto.product.controller;

import java.util.List;

public class CreateOrderRequest {
    private Long userId;
    private List<Item> items;


    public static class Item { private Long productId; private Integer quantity; public Long getProductId() { return productId;} public void setProductId(Long productId){this.productId = productId;} public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){this.quantity = q;} }


    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}

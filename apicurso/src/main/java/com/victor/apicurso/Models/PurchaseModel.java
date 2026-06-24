package com.victor.apicurso.Models;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Map;

public class PurchaseModel {
    
    private String id;
    
    private String userId;
    
    private float amount;
    
    private Map<String, Integer> purchaseItem;
    
    @JsonCreator

    public PurchaseModel() {
    }

    public PurchaseModel(String id, String userId, float amount, Map<String, Integer> purchaseItem) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.purchaseItem = purchaseItem;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Map<String, Integer> getPurchaseItem() {
        return purchaseItem;
    }

    public void setPurchaseItem(Map<String, Integer> purchaseItem) {
        this.purchaseItem = purchaseItem;
    }
}

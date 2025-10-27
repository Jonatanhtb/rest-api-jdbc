package jiu.ac.rest_api_jdbc.service;


import jiu.ac.rest_api_jdbc.model.Purchase;
import jiu.ac.rest_api_jdbc.repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    public Purchase getPurchaseById(int id) {
        Purchase purchase = purchaseRepository.findById(id);
        double newTotalPrice = purchase.getTotalPrice() * 1.05;
        purchase.setTotalPrice(newTotalPrice);
        return purchase;
    }

    public int addPurchase(Purchase purchase) {
        return purchaseRepository.save(purchase);
    }

    public int updatePurchase(Purchase purchase) {
        return purchaseRepository.update(purchase);
    }

    public int deletePurchase(int id) {
        return purchaseRepository.delete(id);
    }
}

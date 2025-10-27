package jiu.ac.rest_api_jdbc.controller;

import jiu.ac.rest_api_jdbc.model.Purchase;
import jiu.ac.rest_api_jdbc.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @GetMapping("/hello")
    public String helloPurchase() {
        return "Hello from Purchase Controller!";
    }

    @GetMapping
    public List<Purchase> getAllPurchases() {
        return purchaseService.getAllPurchases();
    }

    @GetMapping("/{id}")
    public Purchase getPurchaseById(@PathVariable int id) {
        return purchaseService.getPurchaseById(id);
    }

    @PostMapping
    public String addPurchase(@RequestBody Purchase purchase) {
        purchaseService.addPurchase(purchase);
        return "Purchase added successfully!";
    }

    @PutMapping("/{id}")
    public String updatePurchase(@PathVariable int id, @RequestBody Purchase purchase) {
        purchase.setPurchaseId(id);
        purchaseService.updatePurchase(purchase);
        return "Purchase updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deletePurchase(@PathVariable int id) {
        purchaseService.deletePurchase(id);
        return "Purchase deleted successfully!";
    }
}

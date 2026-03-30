package com.example.trading_app.controller;


import com.example.trading_app.entity.Stock;
import com.example.trading_app.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    @Autowired
    private StockService service;

    //  BUY
    @PostMapping("/buy")
    public Stock buyStock(@RequestBody Stock stock) {
        return service.buyStock(stock);
    }

    //  SELL
    @PostMapping("/sell")
    public String sellStock(@RequestParam String stockName,
                            @RequestParam int quantity) {
        return service.sellStock(stockName, quantity);
    }

    //  VIEW PORTFOLIO
    @GetMapping
    public List<Stock> getAllStocks() {
        return service.getAllStocks();
    }

    //  DELETE
    @DeleteMapping("/{id}")
    public String deleteStock(@PathVariable Long id) {
        service.deleteStock(id);
        return "Deleted successfully";
    }
}
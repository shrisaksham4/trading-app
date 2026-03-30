package com.example.trading_app.controller;

import com.example.trading_app.entity.Stock;
import com.example.trading_app.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UIController {

    @Autowired
    private StockService service;

    // Home Page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // BUY
    @PostMapping("/buy")
    public String buyStock(@RequestParam String stockName,
                           @RequestParam int quantity,
                           @RequestParam double price) {

        service.buyStock(new Stock(null, stockName, quantity, price));
        return "redirect:/";
    }

    // SELL
    @PostMapping("/sell")
    public String sellStock(@RequestParam String stockName,
                            @RequestParam int quantity) {

        service.sellStock(stockName, quantity);
        return "redirect:/";
    }

    // VIEW PORTFOLIO
    @GetMapping("/portfolio")
    public String viewPortfolio(Model model) {
        List<Stock> stocks = service.getAllStocks();
        model.addAttribute("stocks", stocks);
        return "portfolio";
    }
}
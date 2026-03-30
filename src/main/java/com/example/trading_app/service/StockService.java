package com.example.trading_app.service;

import com.example.trading_app.entity.Stock;
import com.example.trading_app.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    @Autowired
    private StockRepository repository;

    // buy stock
    public Stock buyStock(Stock stock) {
        Optional<Stock> existing = repository.findByStockName(stock.getStockName());

        if (existing.isPresent()) {
            Stock s = existing.get();
            s.setQuantity(s.getQuantity() + stock.getQuantity());
            return repository.save(s);
        } else {
            return repository.save(stock);
        }
    }

    // SELL STOCK
    public String sellStock(String stockName, int quantity) {
        Stock stock = repository.findByStockName(stockName)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        if (stock.getQuantity() < quantity) {
            return "Not enough stock to sell";
        }

        stock.setQuantity(stock.getQuantity() - quantity);

        if (stock.getQuantity() == 0) {
            repository.delete(stock);
        } else {
            repository.save(stock);
        }

        return "Stock sold successfully";
    }

    // GET ALL STOCKS (PORTFOLIO)
    public List<Stock> getAllStocks() {
        return repository.findAll();
    }

    // DELETE STOCK
    public void deleteStock(Long id) {
        repository.deleteById(id);
    }
}

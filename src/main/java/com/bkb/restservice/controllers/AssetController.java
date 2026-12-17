package com.bkb.restservice.controllers;

import java.util.List;
import java.util.concurrent.CompletionStage;

import com.bkb.restservice.models.Watchlist.WatchlistRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bkb.restservice.models.Back4AppWatchlist;
import com.bkb.restservice.models.StockPrice;
import com.bkb.restservice.services.StockPriceService;
import com.bkb.restservice.services.WatchlistService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

// Controller is the entry into the backend service 
@RestController
@CrossOrigin(origins = "http://localhost:8080")
public class AssetController {

    @Autowired
    private WatchlistService watchlistService;

    @PutMapping("asset/hydrate")
    public CompletionStage<Void> enableWatchlist(@RequestParam(value = "watchlistName") String watchlistName) {
        return watchlistService.enableWatchlist(watchlistName);
    }
}
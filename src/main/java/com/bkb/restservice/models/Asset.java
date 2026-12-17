package com.bkb.restservice.models;
package com.bkb.restservice.models;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "assets")
public class Asset {
   @Id
   private String id;

   private String name;

   private String symbol;

   private String watchlistId;

 public record AssetRecord(String id, String symbol, String name, double price, double pct) {}

}
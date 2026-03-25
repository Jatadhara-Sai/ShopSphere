package com.shopsphere.inventory.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inventory")
public class InventoryItem {

	@Id
	@Column(name = "ProductID")
	private String productId;

	@Column(name = "StockLevel")
	private Integer stockLevel;

	@Column(name = "SupplierID")
	private String supplierId;

	@Column(name = "ReorderThreshold")
	private Integer reorderThreshold;

}
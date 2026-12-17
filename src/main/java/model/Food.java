package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Food {
	private int foodId;
	private String foodName;
	private LocalDate expirationDate;
	private BigDecimal quantity;
	private String storage;
	private String storageOther;
	private String unit;
	private String memo;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	public LocalDate getExpirationDate() {
		return expirationDate;
	}
	public void setExpirationDate(LocalDate expirationDate) {
		this.expirationDate = expirationDate;
	}
	public BigDecimal getQuantity() {
		return quantity;
	}
	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}
	public String getStorage() {
		return storage;
	}
	public void setStorage(String storage) {
		this.storage = storage;
	}
	public String getStorageOther() {
		return storageOther;
	}
	public void setStorageOther(String storageOther) {
		this.storageOther = storageOther;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
	
	public int getFoodId() {
		return this.foodId;
	}
	public void setFoodId(int Id) {
		this.foodId = Id;
	}
	
	public String getFoodName() {
		return this.foodName;
	}
	public void setFoodName(String Name) {
		this.foodName = Name;
	}
	
	
}

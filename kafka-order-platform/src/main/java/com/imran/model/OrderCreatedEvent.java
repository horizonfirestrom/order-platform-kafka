package com.imran.model;

import java.time.Instant;

public class OrderCreatedEvent {
	private String orderId;
	private double amount;
	private String status;
	private Instant createdAt;
	
	public OrderCreatedEvent() {
	}
	public OrderCreatedEvent(String orderId, double amount, String status, Instant createdAt) {
		super();
		this.orderId = orderId;
		this.amount = amount;
		this.status = status;
		this.createdAt = createdAt;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	

}

package com.clt.order_service.dto;

public class OrderResponseDTO {
	
	
	private Long orderid;
	private Long productId;
	private int quantity;
	private double totalprice;	
	
	// product details
	
	private String productname;
	private double productprice;
	
	public OrderResponseDTO(){}
	public OrderResponseDTO(Long orderid, Long productId, int quantity, double totalprice, String productname,
			double productprice) {
		super();
		this.orderid = orderid;
		this.productId = productId;
		this.quantity = quantity;
		this.totalprice = totalprice;
		this.productname = productname;
		this.productprice = productprice;
	}
	

		
		
		
	public Long getOrderid() {
		return orderid;
	}
	public void setOrderid(Long orderid) {
		this.orderid = orderid;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(double totalprice) {
		this.totalprice = totalprice;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public double getProductprice() {
		return productprice;
	}
	public void setProductprice(double productprice) {
		this.productprice = productprice;
	}
	
	
	
	
}

package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CartItemRequestDto {

	private Long userId;
	private Long productId;
	private Integer quantity;
	public Long getProductId() {
		// TODO Auto-generated method stub
		return null;
	}
}

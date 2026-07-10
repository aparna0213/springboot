package com.tejait.batch16.dto;

public class CustomerResponseDto {
	//customer
	private Integer customerId;
		private String CustomerName;
		private String address;
		//card details
		private Integer cardId;
		public Integer getCustomerId() {
			return customerId;
		}
		public void setCustomerId(Integer customerId) {
			this.customerId = customerId;
		}
		public Integer getCardId() {
			return cardId;
		}
		public void setCardId(Integer cardId) {
			this.cardId = cardId;
		}
		private long cardNum;
		private String cardType;
		//private int cvv;
		//private int pin;
		
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public long getCardNum() {
			return cardNum;
		}
		public void setCardNum(long cardNum) {
			this.cardNum = cardNum;
		}
		public String getCardType() {
			return cardType;
		}
		public void setCardType(String cardType) {
			this.cardType = cardType;
		}
		public String getCustomerName() {
			return CustomerName;
		}
		public void setCustomerName(String customerName) {
			CustomerName = customerName;
		}
		
	

}

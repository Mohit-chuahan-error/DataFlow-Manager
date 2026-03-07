package com.example.demo.Pojo;

import java.util.List;

public class IrcontactRequest {

	 private String train;
	    private String addressone;
	    private String addresstwo;
	    private String addressthree;
	    private List<String> additional_address;
	    private String contactNo;
	    private List<String> tollFree;
		public String getTrain() {
			return train;
		}
		public void setTrain(String train) {
			this.train = train;
		}
		public String getAddressone() {
			return addressone;
		}
		public void setAddressone(String addressone) {
			this.addressone = addressone;
		}
		public String getAddresstwo() {
			return addresstwo;
		}
		public void setAddresstwo(String addresstwo) {
			this.addresstwo = addresstwo;
		}
		public String getAddressthree() {
			return addressthree;
		}
		public void setAddressthree(String addressthree) {
			this.addressthree = addressthree;
		}
		public List<String> getAdditional_address() {
			return additional_address;
		}
		public void setAdditional_address(List<String> additional_address) {
			this.additional_address = additional_address;
		}
		public String getContactNo() {
			return contactNo;
		}
		public void setContactNo(String contactNo) {
			this.contactNo = contactNo;
		}
		public List<String> getTollFree() {
			return tollFree;
		}
		public void setTollFree(List<String> tollFree) {
			this.tollFree = tollFree;
		}
		@Override
		public String toString() {
			return "IrcontactRequest [train=" + train + ", addressone=" + addressone + ", addresstwo=" + addresstwo
					+ ", addressthree=" + addressthree + ", additional_address=" + additional_address + ", contactNo="
					+ contactNo + ", tollFree=" + tollFree + "]";
		}
	    
	    
}

package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ir_contact")
public class Ircontact {
	
	@Id
    @Column(name = "TRAIN")
    private String train;

    @Column(name = "ADDRESS_ONE")
    private String addressone;

    @Column(name = "ADDRESS_TWO")
    private String addresstwo;

    @Column(name = "ADDRESS_THREE")
    private String addressthree;

    @Column(name = "ADDITIONAL_ADDRESS")
    private String additional_address;

    @Column(name = "CONTACT_NO")
    private String contactNo;

    @Column(name = "TOLL_FREE")
    private String tollFree;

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

	public String getAdditional_address() {
		return additional_address;
	}

	public void setAdditional_address(String additional_address) {
		this.additional_address = additional_address;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getTollFree() {
		return tollFree;
	}

	public void setTollFree(String tollFree) {
		this.tollFree = tollFree;
	}

	@Override
	public String toString() {
		return "Ircontact [train=" + train + ", addressone=" + addressone + ", addresstwo=" + addresstwo
				+ ", addressthree=" + addressthree + ", additional_address=" + additional_address + ", contactNo="
				+ contactNo + ", tollFree=" + tollFree + "]";
	}
    
    
}

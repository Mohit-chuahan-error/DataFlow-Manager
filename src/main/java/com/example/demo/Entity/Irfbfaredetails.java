package com.example.demo.Entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "IR_FB_FARE_DETAILS")
public class Irfbfaredetails {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OID")
    private Long oid;

    @Column(name = "PASSENGER_NO")
    private String passengerNo;

    @Column(name = "SEGMENT_NO")
    private String segmentNo;

    @Column(name = "BASE_FARE")
    private Double baseFare;

    @Column(name = "SEAT_NO")
    private String seatNo;

    @Column(name = "SEAT_PRICE")
    private Double seatPrice;

    @Column(name = "PLATFORM_CHARGE")
    private Double platformCharge;

    @Column(name = "GST")
    private Double gst;

    @Column(name = "BAGGAGE_AMOUNT")
    private Double baggageAmount;

    @Column(name = "DISCOUNT")
    private Double discount;

    @Column(name = "CREATION_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date creationTime;

    // Getters and Setters
    public Long getOid() {
        return oid;
    }

    public void setOid(Long oid) {
        this.oid = oid;
    }

    public String getPassengerNo() {
        return passengerNo;
    }

    public void setPassengerNo(String passengerNo) {
        this.passengerNo = passengerNo;
    }

    public String getSegmentNo() {
        return segmentNo;
    }

    public void setSegmentNo(String segmentNo) {
        this.segmentNo = segmentNo;
    }

    public Double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(Double baseFare) {
        this.baseFare = baseFare;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public Double getSeatPrice() {
        return seatPrice;
    }

    public void setSeatPrice(Double seatPrice) {
        this.seatPrice = seatPrice;
    }

    public Double getPlatformCharge() {
        return platformCharge;
    }

    public void setPlatformCharge(Double platformCharge) {
        this.platformCharge = platformCharge;
    }

    public Double getGst() {
        return gst;
    }

    public void setGst(Double gst) {
        this.gst = gst;
    }

    public Double getBaggageAmount() {
        return baggageAmount;
    }

    public void setBaggageAmount(Double baggageAmount) {
        this.baggageAmount = baggageAmount;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Date getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(Date creationTime) {
        this.creationTime = creationTime;
    }

	@Override
	public String toString() {
		return "Irfbfaredetails [oid=" + oid + ", passengerNo=" + passengerNo + ", segmentNo=" + segmentNo
				+ ", baseFare=" + baseFare + ", seatNo=" + seatNo + ", seatPrice=" + seatPrice + ", platformCharge="
				+ platformCharge + ", gst=" + gst + ", baggageAmount=" + baggageAmount + ", discount=" + discount
				+ ", creationTime=" + creationTime + "]";
	}
    
    
}
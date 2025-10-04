package com.example.demo.Entity;


import java.util.Date;

import jakarta.persistence.*;


@Entity
@Table(name = "IR_FB_TRANSACTION")
public class Irfbtransaction {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TRANSACTION_ID") 
    private Long transactionId;      

    @Column(name = "TOTAL_CHARGE")    
    private String totalCharge;

    @Column(name = "CREATION_TIME")  
    @Temporal(TemporalType.TIMESTAMP)  
    private Date creationTime;

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public String getTotalCharge() {
		return totalCharge;
	}

	public void setTotalCharge(String totalCharge) {
		this.totalCharge = totalCharge;
	}

	public Date getCreationTime() {
		return creationTime;
	}

	public void setCreationTime(Date creationTime) {
		this.creationTime = creationTime;
	}

	@Override
	public String toString() {
		return "Irfbtransaction [transactionId=" + transactionId + ", totalCharge=" + totalCharge + ", creationTime="
				+ creationTime + "]";
	}

    
    
    

}

package com.bank.example.Smart.Banking.Management.System.entity;

import java.time.LocalDateTime;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name = "qrpayment")
public class QRPayment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(columnDefinition = "TEXT")
	private String qr_code;
	private double amount;
	private LocalDateTime paymentDate = LocalDateTime.now();
	private String merchant;
	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;

}



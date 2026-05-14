package com.bank.example.Smart.Banking.Management.System.entity;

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
@Table(name = "frauddetection")
public class Fraud_detection {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String reason;
	private RiskLevel risk_level;
	private FraudAction action;
	@ManyToOne
	@JoinColumn(name = "transaction_id")
	private Transaction transaction;

}


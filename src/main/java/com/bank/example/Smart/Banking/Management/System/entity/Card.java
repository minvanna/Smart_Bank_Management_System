package com.bank.example.Smart.Banking.Management.System.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name = "card")
public class Card {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true, nullable = false, length = 16)
	private String card_number;
	@Column(nullable = false)
	private String cvv;
	private LocalDate expire_date;
	@Column(nullable = false)
	private String pin;
	@OneToOne
	@JoinColumn(name = "account_id")
	private Account account;// កាតមួយ ភ្ជាប់ទៅគណនីមួយ (One-to-One)

}


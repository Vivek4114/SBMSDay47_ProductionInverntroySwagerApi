package com.nit.model;

import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name = "Product676")
public class Product {
	
	@Id
	@SequenceGenerator(name = "prodseq", sequenceName = "Prod_Seq", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "prodseq", strategy = GenerationType.SEQUENCE)
	Integer productId;
	
	@NonNull
	@Column(length = 30)
	String productName;
	
	@NonNull
	Double price;
	
	@NonNull
	Integer quantity;

}

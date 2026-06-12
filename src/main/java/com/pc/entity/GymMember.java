package com.pc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name="SmartGym_tb")
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
public class GymMember {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer memberId;
	@NonNull
	private String memberName;
	@NonNull
	private String memberShipType;
	@NonNull
	private Integer memberShipDuration;
	@NonNull
	private Double fees;
}

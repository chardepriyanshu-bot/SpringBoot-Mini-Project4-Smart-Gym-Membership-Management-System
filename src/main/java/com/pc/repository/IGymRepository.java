package com.pc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pc.entity.GymMember;

public interface IGymRepository extends JpaRepository<GymMember, Integer> {

}

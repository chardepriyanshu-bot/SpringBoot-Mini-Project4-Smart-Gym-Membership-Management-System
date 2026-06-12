package com.pc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pc.entity.GymMember;
import com.pc.repository.IGymRepository;

@Service
public class IGymServiceImpl implements IGymService {

	@Autowired
	private IGymRepository repository;
	
	@Override
	public String addMember(GymMember member) {
		GymMember m=repository.save(member);
		return "Member is successfully addded with Id"+m.getMemberId();
	}

	@Override
	public String addAllMembers(List<GymMember> members) {
		repository.saveAll(members);
		return "All member is added successfully ";
	}

	@Override
	public GymMember getMemberById(Integer id) {
		Optional<GymMember> m=repository.findById(id);
		return m.orElseThrow(()->new IllegalArgumentException("Invalid Id"));
	}

	@Override
	public List<GymMember> getAllMembers() {
		List<GymMember> list=repository.findAll();
		return list;
	}

	@Override
	public String updateMember(GymMember member) {
		GymMember m=repository.save(member);
		return "Member is successfully updated with Id"+m.getMemberId();
	}

	@Override
	public String removeMemberById(Integer id) {
		repository.deleteById(id);
		return "Member is successfully deleted with Id"+id;
	}

	@Override
	public String removeAllMembers() {
		repository.deleteAll();
		return "All Member is successfully deleted ";
	}

	@Override
	public Long totalMembers() {
		return repository.count();
	}

	@Override
	public Boolean memberExists(Integer id) {
		return repository.existsById(id);
	}

}

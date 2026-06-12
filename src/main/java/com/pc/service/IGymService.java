package com.pc.service;

import java.util.List;

import com.pc.entity.GymMember;

public interface IGymService {
	public String addMember(GymMember member);
	public String addAllMembers(List<GymMember> members);
	public GymMember getMemberById(Integer id);
	public List<GymMember> getAllMembers();
	public String updateMember(GymMember member);
	public String removeMemberById(Integer id);
	public String removeAllMembers();
	public Long totalMembers();
	public Boolean memberExists(Integer id);
}

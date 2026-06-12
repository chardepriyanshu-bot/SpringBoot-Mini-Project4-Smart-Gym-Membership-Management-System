package com.pc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.pc.entity.GymMember;
import com.pc.service.IGymService;

@Controller
public class GymController {

	@Autowired
	private IGymService service;
	
	public void addMember(GymMember member) {
		System.out.println(service.addMember(member));
	}
	public void addAllMembers(List<GymMember> member) {
		System.out.println(service.addAllMembers(member));
	}
	public void getMemberById(Integer id) {
		System.out.println(service.getMemberById(id));
	}
	public void getAllMembers() {
		service.getAllMembers().forEach(System.out::println);
	}
	public void updateMember(GymMember member) {
		System.out.println(service.updateMember(member));
	}
	public void removeMemberById(Integer id) {
		System.out.println(service.removeMemberById(id));
	}
	public void removeAllMembers() {
		System.out.println(service.removeAllMembers());
	}
	public void totalMember() {
		System.out.println(service.totalMembers());
	}
	public void memberExists(Integer id) {
		if(service.memberExists(id)) System.out.println("Id: "+id+" exists in database");
		else System.out.println("Not Exists");
	}
}

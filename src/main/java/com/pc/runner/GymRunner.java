package com.pc.runner;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.pc.controller.GymController;
import com.pc.entity.GymMember;

@Component
public class GymRunner implements CommandLineRunner{
	
	@Autowired
	private GymController ctrl;
	Scanner sc;
	
	public GymMember inputMember() {
		sc=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=sc.nextLine();
		System.out.println("Enter membership type:");
		String memberShipType=sc.nextLine();
		System.out.println("Enter Duration:");
		int duration= Integer.parseInt(sc.nextLine());
		System.out.println("Enter Fees:");
		double fees= Double.parseDouble(sc.nextLine());
		return new GymMember(name,memberShipType,duration,fees);
	}
	
	
	@Override
	public void run(String... args) throws Exception {
		sc=new Scanner(System.in);
		GymRunner r=new GymRunner();
		try {
			boolean isContinue=true;
			do {
				
				System.out.println("""
					1. Registeration one member
					2. Register Add All Memeber
					3. Get Member by Id
					4. Get All Member
					5. Update Member
					6. Remove by Id
					7. Remove All
					8. Total Memeber
					9. Memeber Exists
					Enter your choice number:	
						""");
				Integer choice=Integer.parseInt(sc.nextLine());
				
				switch(choice) {
				case 1:
					ctrl.addMember(r.inputMember());
					break;
				case 2:
					List<GymMember> list=new LinkedList<>();
					System.out.println("Enter number of member:");
					int size=Integer.parseInt(sc.nextLine());
					for(int i=0;i<size;i++) {
						list.add(r.inputMember());
					}
					ctrl.addAllMembers(list);
					break;
				case 3:
					System.out.println("Enter Id:");
					int id=Integer.parseInt(sc.nextLine());
					ctrl.getMemberById(id);
					break;
				case 4:
					ctrl.getAllMembers();
					break;
				case 5:
					System.out.println("Enter Id:");
					int id3= Integer.parseInt(sc.nextLine());
					System.out.println("Enter name:");
					String name=sc.nextLine();
					System.out.println("Enter membership type:");
					String memberShipType=sc.nextLine();
					System.out.println("Enter Duration:");
					int duration= Integer.parseInt(sc.nextLine());
					System.out.println("Enter Fees:");
					double fees= Double.parseDouble(sc.nextLine());
				
					ctrl.updateMember(new GymMember(id3,name,memberShipType,duration,fees));
					break;
				case 6:
					System.out.println("Enter Id:");
					int id1=Integer.parseInt(sc.nextLine());
					ctrl.removeMemberById(id1);
					break;
				case 7:
					ctrl.removeAllMembers();
					break;
				case 8:
					ctrl.totalMember();
					break;
				case 9:
					System.out.println("Enter Id:");
					int id2=Integer.parseInt(sc.nextLine());
					ctrl.memberExists(id2);
					break;
				default:
					System.err.println("Invalid Number");	
				}
				
				System.out.println("Do you want contine? (Y/N)");
				char c=sc.nextLine().charAt(0);
				if(Character.toUpperCase(c)=='N') isContinue=false;
				
			}while(isContinue);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();
	}

}

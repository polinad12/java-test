package com.sibsutis;
import com.sibsutis.devices.*;
public class Main {
	public static void main(String[] args) {
		Device pc = new PersonalComputer(1, 50000, "192.168.1.100");
		Device phone = new Phone(2, 30000);
		
		System.out.println(pc.print());
		System.out.println(phone.print());
	}
}

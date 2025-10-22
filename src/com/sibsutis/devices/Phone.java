package com.sibsutis.devices;
public class Phone extends Device {
	public Phone( int id, int price) {
		super(id, price, null);
	}
	public Phone(int id, int price, String ip) {
		super(id, price, ip);
	}
	@Override
	public String getDeviceType() {
		return "Phone";
	}
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		
		Phone device = (Phone) o;
		
		if (getId() != device.getId()) return false;
		if (getPrice() != device.getPrice()) return false;
		
		String ip1 = getIp();
		String ip2 = device.getIp();
		return ip1 == null ? ip2 == null : ip1.equals(ip2);
	}
	@Override
	public int hashCode() {
		int result = getId();
		result = 31 * result + getPrice();
		String ip = getIp();
		result = 31 * result + (ip != null ? ip.hashCode() : 0);
		return result;
	}
}

package come.mbc.addr.dto; 

public class AddressBookDto {
    
    private String name;
    private int age;
    private int phone;
    private String address;
    private String memo;
	
    // 🔥🔥🔥 ■■■ [주소록화 변신 완료] 1. 기본 생성자 (빈 상자 개설방) 추가! ■■■
    public AddressBookDto() {
    }

    // 🔥🔥🔥 ■■■ [주소록화 변신 완료] 2. 5칸짜리 재료를 순서대로 받아 채워 넣는 진짜 조립방 생성! ■■■
    public AddressBookDto(String name, int age, int phone, String address, String memo) {
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.address = address;
        this.memo = memo;
    }

    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}
	
	@Override
	public String toString() {
		return "AddressBookDto [name=" + name + ", age=" + age + ", phone=" + phone + ", address=" + address + ", memo="
				+ memo + "]";
	}
}
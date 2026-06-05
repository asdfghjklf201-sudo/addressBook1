package come.mbc.addr.main;

import java.util.Scanner;

import come.mbc.addr.dao.addressdao;
import come.mbc.addr.dto.AddressBookDto; // 대소문자 정확히 매칭 필수

public class maine {

	public static void main(String[] args) {
		//menu 
		//추가
		//삭제
		//검색- 이름,주소,메모
		//수정-
		//모두출력
		//데이터 저장
		Scanner sc = new Scanner(System.in);
		
		// 학생정보 관리 클래스
		// 21번째 줄을 아래와 같이 변경
		addressdao dao = new addressdao(); // 2. 이제 정상적으로 인식이 됩니다.
		
		// menu
		while(true) {
			System.out.println("주소록 프로그램 >>>>>>>>>>>");
			System.out.println("1. 주소록 추가");
			System.out.println("2. 주소록 삭제");
			System.out.println("3. 주소록 검색");
			System.out.println("4. 주소록 수정");	
			System.out.println("5. 모두  출력");
			
			System.out.print("작업 >> ");
			int work = sc.nextInt();
			
			switch(work) {
				case 1:
					dao.insert();
					break;
				case 2:
					dao.delete();
					break;
				case 3:
					dao.select();
					break;
				case 4:
					dao.update();
					break;
				case 5:
					dao.allprint();
					break;	
			}
		}
	}
}
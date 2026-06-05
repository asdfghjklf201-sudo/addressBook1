package come.mbc.addr.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import come.mbc.addr.dto.AddressBookDto;

public class fileproc {
	
	// 하드디스크에 생성될 진짜 주소록 메모장 파일 위치 지정! (C:\tmp 폴더가 컴퓨터에 있어야 해요!)
	private File file = new File("c:\\tmp\\addressbook.txt");

	// 🔥🔥🔥 ■■■ [백업 엔진] 최신 장부(alist)를 건네받아 하드디스크 메모장에 쫙 저장하는 기능 ■■■
	public void fileSave(ArrayList<AddressBookDto> alist) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(file));
			
			for (int i = 0; i < alist.size(); i++) {
				AddressBookDto dto = alist.get(i);
				
				// 이승원-28-1023776163-인천-동기 모양으로 부품 간에 하이픈 포장 끈 묶기!
				String str = dto.getName() + "-" + dto.getAge() + "-" + dto.getPhone() + "-"
							+ dto.getAddress() + "-" + dto.getMemo();
				
				bw.write(str);
				bw.newLine(); // 한 명 다 적으면 다음 줄로 이동!
			}
			bw.close(); // 파일 쓰기 밸브 잠그기
			System.out.println(">> 주소록 데이터가 하드디스크에 안전하게 저장되었습니다.");
			
		} catch (IOException e) {
			System.out.println("파일 백업 저장 중 오류가 발생했습니다.");
		}
	}
	
	// 🔥🔥🔥 ■■■ [복구 엔진] 프로그램이 켜질 때 메모장을 읽어서 텅 빈 장부(alist)를 복구하는 기능 ■■■
	public void fileLoad(ArrayList<AddressBookDto> alist) {
		if(file.exists()) {
			try {
				BufferedReader br = new BufferedReader(new FileReader(file));
				String str;
				
				while((str = br.readLine()) != null) {
					// 하이픈(-) 기호를 기준으로 글자 쪼개서 원자재 분리하기
					String split[] = str.split("-");
					
					String name = split[0];
					int age = Integer.parseInt(split[1]);
					int phone = Integer.parseInt(split[2]);
					String address = split[3];
					String memo = split[4];
					
					// 쪼갠 원자재로 DTO 상자를 다시 조립해서 장부(alist)에 차곡차곡 리로드!
					alist.add(new AddressBookDto(name, age, phone, address, memo));
				}
				br.close(); 
				System.out.println(">> 기존 파일에서 주소록 데이터를 성공적으로 복구하여 불러왔습니다.");
				
			} catch (IOException e) {
				System.out.println("파일 로딩 중 오류가 발생했습니다.");
			}
		} else {
			// 최초 실행이라 C드라이브에 파일이 아예 없다면? 테스트용 샘플 1개만 기본으로 심어두기!
			alist.add(new AddressBookDto("이승원", 28, 1234, "인천", "동기"));
			
			// 기본 장부 채웠으니 파일도 즉시 개설해 두기!
			fileSave(alist);
		}
	}
}
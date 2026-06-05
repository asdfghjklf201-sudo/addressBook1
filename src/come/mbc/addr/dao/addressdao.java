package come.mbc.addr.dao;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import come.mbc.addr.dto.AddressBookDto;
import come.mbc.addr.file.fileproc; 

public class addressdao {
    
    Scanner sc = new Scanner(System.in);
    private ArrayList<AddressBookDto> alist = new ArrayList<AddressBookDto>();
    private fileproc fp = new fileproc();

    public addressdao() {
        fp.fileLoad(alist);
    }
    
    // 1. 주소록 추가 기능
    public void insert() {
        System.out.println("주소록 추가 >>");
        
        System.out.print("이름 = "); String name = sc.next();
        System.out.print("나이 = "); int age = sc.nextInt();
        System.out.print("전화번호(숫자만) = "); int phone = sc.nextInt();
        System.out.print("주소 = "); String address = sc.next();
        System.out.print("메모 = "); String memo = sc.next();
        
        AddressBookDto dto = new AddressBookDto(name, age, phone, address, memo);
        alist.add(dto);
        
        System.out.println("성공적으로 추가되었습니다.");
        
        fp.fileSave(alist);
        allprint();
    }

    // 2. 주소록 삭제 기능 (💡 튠업: 안전하게 이름 + 주소 동시 일치 버전으로 패치!)
    public void delete() {
        System.out.println("주소록 안전 삭제 >>");
        
        System.out.print("삭제할 사람의 이름 입력 = ");
        String name = sc.next();
        
        System.out.print("삭제할 사람의 현재 주소 입력 = ");
        String address = sc.next();
        
        int index = -1; 
        
        // 🔥 헐렁한 || 모드를 버리고 깐깐한 && 모드로 변경하여 엄한 사람 삭제 방지!
        for (int i = 0; i < alist.size(); i++) {
            AddressBookDto target = alist.get(i);
            
            if (name.equals(target.getName()) && address.equals(target.getAddress())) {
                index = i; 
                break;     
            } 
        } 
        
        if (index == -1) {
            System.out.println("입력하신 이름과 주소가 일치하는 정보를 찾을 수 없습니다.");
        } else {
            AddressBookDto removeAddress = alist.remove(index);
            System.out.println(removeAddress.getName() + " 님의 주소록 정보를 성공적으로 삭제하였습니다.");
            
            fp.fileSave(alist);
            allprint(); 
        }
    }
       
    // 3. 주소록 검색 기능
    public void select() {
        System.out.println("주소록 검색 >>");
        
        System.out.print("검색할 이름 입력 = "); String name = sc.next();
        System.out.print("검색할 메모 입력 = "); String memo = sc.next();
        
        int count = 0; 
        System.out.println("=== [수색 결과 목록] ===");
        
        for (int i = 0; i < alist.size(); i++) {
            AddressBookDto target = alist.get(i);
            if (name.equals(target.getName()) || memo.equals(target.getMemo())) {
                System.out.println("[" + (i+1) + "번방] 이름: " + target.getName() + " | 전화번호: " + target.getPhone());
                count++; 
            }
        } 
        
        if (count == 0) {
            System.out.println("검색하신 이름이나 메모와 일치하는 주소록 정보를 찾을 수 없습니다.");
        } else {
            System.out.println("총 " + count + "명의 주소록을 성공적으로 찾아내어 출력했습니다!");
        }
    }

    // 4. 주소록 수정 기능 (💡 튠업: 잘못된 번호 입력 시 셧다운 방지 패치!)
    public void update() {
        System.out.println("주소록 안전 수정 >>");
        
        System.out.print("수정할 사람의 이름 입력 = "); String name = sc.next();
        System.out.print("수정할 사람의 현재 주소 입력 = "); String address = sc.next();
        
        int count = 0; 
        System.out.println("=== [수색 결과 목록] ===");
        
        for (int i = 0; i < alist.size(); i++) {
            AddressBookDto target = alist.get(i);
            if (name.equals(target.getName()) && address.equals(target.getAddress())) {
                System.out.println("[" + i + "번방] 이름: " + target.getName() 
                                   + " | 나이: " + target.getAge() 
                                   + " | 번호: " + target.getPhone() 
                                   + " | 주소: " + target.getAddress() 
                                   + " | 메모: " + target.getMemo());
                count++; 
            } 
        } 
        
        if (count == 0) {
            System.out.println("입력하신 이름과 주소가 일치하는 정보를 찾을 수 없습니다.");
        } else {
            System.out.println("--------------------------------------");
            System.out.print("위 목록 중 진짜로 수정할 방 번호(숫자)를 입력하세요 >> ");
            int selectIndex = sc.nextInt();
            
            // 🔥🔥🔥 [방어막 장착] 입력한 숫자가 장부 범위를 벗어나면 강제 캔슬하여 에러 방지! ■■■
            if (selectIndex < 0 || selectIndex >= alist.size()) {
                System.out.println("🚨 [경고] 존재하지 않는 방 번호입니다. 수정 공정을 취소합니다.");
                return; // update() 메서드 강제 종료하고 메뉴판으로 튕겨내기
            }
            
            System.out.println("★ 수정할 대상을 확보했습니다. 새로운 데이터를 입력해 주세요.");
            System.out.print("새로운 전화번호 입력 = "); int newPhone = sc.nextInt();
            System.out.print("새로운 메모 입력 = "); String newMemo = sc.next();
            
            AddressBookDto addressBook = alist.get(selectIndex);
            addressBook.setPhone(newPhone); 
            addressBook.setMemo(newMemo);       
            
            System.out.println(addressBook.getName() + " 님의 정보가 안전하게 수정되었습니다!");
            
            fp.fileSave(alist);
            allprint();
        } 
    } 
    
    // 5. 모두 출력 기능
    public void allprint() {
        System.out.println("=== 주소록 파일 인쇄 공정 개시 ===");
        File printFile = new File("c:\\tmp\\최종.txt");
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(printFile));
            bw.write("=================================================="); bw.newLine();
            bw.write("               ★ 사장님 결재용 주소록 최종 보고서 ★               "); bw.newLine();
            bw.write("=================================================="); bw.newLine();
            
            for (int i = 0; i < alist.size(); i++) {
                AddressBookDto dto = alist.get(i);
                String reportLine = "[" + (i+1) + "번] 이름: " + dto.getName() 
                                  + " | 나이: " + dto.getAge() + "세"
                                  + " | 번호: " + dto.getPhone() 
                                  + " | 주소: " + dto.getAddress() 
                                  + " | 메모: " + dto.getMemo();
                bw.write(reportLine); bw.newLine();
            }
            
bw.write("=================================================="); bw.newLine();
            
            // 🔥🔥🔥 ■■■ [실시간 시계 장치 가동] ■■■
            // 1. 현재 윈도우 컴퓨터의 시계에서 날짜와 시간을 통째로 가로채기
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            
            // 2. 가로챈 시계를 "2026-06-04 15:25:30" 모양으로 이쁘게 다듬는 포장지 만들기
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            
            // 3. 포장지로 시계를 싹 감싸서 글자로 변환하기
            String formattedTime = now.format(formatter);
            
            // 🔥🔥🔥 ■■■ [출력 교체] 고정된 날짜 대신 실시간 글자(formattedTime)를 쏙 집어넣기! ■■■
            bw.write("인쇄 완료 일시: " + formattedTime + " | 주소록 공장 시스템 배상"); bw.newLine();
            
            bw.write("=================================================="); bw.newLine();
            bw.close(); 
            System.out.println("▶ [실시간 동기화 복사 완료] C:\\tmp\\주소록_최종보고서.txt 파일 인쇄 완료!");
        } catch (IOException e) {
            System.out.println("🚨 [오류] 파일 출력 인쇄 중 고장이 발생했습니다.");
        }
    }
}

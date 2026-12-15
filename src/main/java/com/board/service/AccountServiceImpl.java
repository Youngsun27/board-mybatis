// 패키지 선언: 이 파일은 com/board/service 폴더에 있음
package com.board.service;

// @Autowired 쓰려면 필요 (Spring이 객체를 자동으로 넣어 줌)
import org.springframework.beans.factory.annotation.Autowired;
// DuplicateKeyException 쓰려면 필요 (PK 중복 에러를 Spring이 바꿔 준 예외)
import org.springframework.dao.DuplicateKeyException;
// @Service 쓰려면 필요 (서비스 클래스 표시)
import org.springframework.stereotype.Service;

// 직접 만든 MemberDTO 가져오기 (회원 데이터 상자)
import com.board.dto.MemberDTO;
// 직접 만든 AccountMapper 가져오기 (회원가입·탈퇴 SQL 호출)
import com.board.mapper.AccountMapper;

// 서비스 구현 클래스 (Spring Bean 등록 → 컨트롤러의 AccountService 자리에 들어감)
@Service
// AccountService 약속을 지키는(구현하는) 클래스
public class AccountServiceImpl implements AccountService {

	// 회원가입·탈퇴 매퍼 (Spring이 자동으로 넣어 줌)
	@Autowired
	// 매퍼를 담는 변수 (위 @Autowired로 자동 주입)
	private AccountMapper accountMapper;


	// ① 회원가입
	// 인터페이스 메서드를 구현한다는 표시 (이름이 틀리면 컴파일 에러)
	@Override
	public boolean register(MemberDTO member) {

		// 에러가 날 수 있는 코드를 try 안에
		try {
			// users 테이블에 저장 (아이디 중복이면 여기서 에러 발생)
			accountMapper.insertMember(member);
			// 가입 성공
			return true;
			// PK(아이디) 중복 에러만 잡음 (다른 에러는 그대로 위로 올라감)
		} catch (DuplicateKeyException e) {
			// 가입 실패 (아이디 중복)
			return false;
		}
	}


	// ② 회원탈퇴
	// 인터페이스 메서드 구현 표시
	@Override
	public boolean withdraw(MemberDTO member) {

		// 1줄 삭제 → true, 0줄(아이디·비밀번호 틀림) → false
		return accountMapper.deleteMember(member) == 1;
	}
}
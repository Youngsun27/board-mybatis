// 패키지 선언: 이 파일은 com/board/service 폴더에 있음
package com.board.service;

// 직접 만든 MemberDTO 가져오기 (회원 데이터 상자)
import com.board.dto.MemberDTO;

// 서비스 인터페이스: 메서드 이름만 정해 두는 약속
public interface AccountService {

	// 회원가입 (성공 true / 아이디 중복 false)
	boolean register(MemberDTO member);

	// 회원탈퇴 (성공 true / 아이디·비밀번호 틀림 false)
	boolean withdraw(MemberDTO member);
}
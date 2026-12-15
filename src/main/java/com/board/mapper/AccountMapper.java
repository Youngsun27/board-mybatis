// 패키지 선언: 이 파일은 com/board/mapper 폴더에 있음
package com.board.mapper;

// @Mapper 쓰려면 필요 (MyBatis 매퍼 표시)
import org.apache.ibatis.annotations.Mapper;

// 직접 만든 MemberDTO 가져오기 (회원 데이터 상자)
import com.board.dto.MemberDTO;

// MyBatis 매퍼 선언 → 메서드 이름 = AccountMapper.xml의 SQL id
@Mapper
// 회원가입·탈퇴 매퍼 인터페이스 (구현 클래스는 MyBatis가 자동 생성)
public interface AccountMapper {

	// 회원가입: users에 한 줄 추가 (아이디가 이미 있으면 PK 에러)
	void insertMember(MemberDTO member);

	// 회원탈퇴: 지운 줄 수 반환 (1 = 성공, 0 = 아이디·비밀번호 틀림)
	int deleteMember(MemberDTO member);
}
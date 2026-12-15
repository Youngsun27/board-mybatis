// 패키지 선언: 이 파일은 com/board/controller 폴더에 있음
package com.board.controller;

// @Autowired 쓰려면 필요 (Spring이 객체를 자동으로 넣어 줌)
import org.springframework.beans.factory.annotation.Autowired;
// @Controller 쓰려면 필요 (컨트롤러 클래스 표시)
import org.springframework.stereotype.Controller;
// Model 쓰려면 필요 (JSP 화면에 값 전달)
import org.springframework.ui.Model;
// @RequestMapping 쓰려면 필요 (주소 ↔ 메서드 연결)
import org.springframework.web.bind.annotation.RequestMapping;
// RequestMethod.GET / POST 쓰려면 필요
import org.springframework.web.bind.annotation.RequestMethod;

// 직접 만든 MemberDTO 가져오기 (회원 데이터 상자)
import com.board.dto.MemberDTO;
// 직접 만든 AccountService 인터페이스 가져오기 (Impl이 아니라 인터페이스)
import com.board.service.AccountService;

// HttpSession 쓰려면 필요 (탈퇴 후 세션 삭제)
import jakarta.servlet.http.HttpSession;

// Spring MVC 컨트롤러 선언 (Spring Bean 등록)
@Controller
// 회원가입·탈퇴 컨트롤러
public class AccountController {

	// 인터페이스 타입으로 받으면 Spring이 AccountServiceImpl을 넣어 줌
	@Autowired
	// 서비스를 담는 변수 (위 @Autowired로 자동 주입)
	private AccountService accountService;


	// ① 회원가입 화면
	// "/register" 주소로 GET 요청
	@RequestMapping(value = "/register", method = RequestMethod.GET)
	public String registerForm() {

		// register View 페이지 반환 (/WEB-INF/views/register.jsp)
		return "register";
	}


	// ② 회원가입 처리
	// "/register" 주소로 POST 요청
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	// member = 폼 값, model = 화면 전달
	public String register(MemberDTO member, Model model) {

		// 가입 시도 (아이디 중복이면 false)
		boolean ok = accountService.register(member);

		// 실패하면
		if (!ok) {
			// 화면에 오류 메시지 전달
			model.addAttribute("error", "이미 사용 중인 아이디입니다.");
			// 회원가입 화면 다시 보여주기
			return "register";
		}

		// 성공 → 로그인 화면 주소로 이동
		return "redirect:/login";
	}


	// ③ 회원탈퇴 화면
	// "/withdraw" 주소로 GET 요청
	@RequestMapping(value = "/withdraw", method = RequestMethod.GET)
	public String withdrawForm() {

		// withdraw View 페이지 반환
		return "withdraw";
	}


	// ④ 회원탈퇴 처리
	// "/withdraw" 주소로 POST 요청
	@RequestMapping(value = "/withdraw", method = RequestMethod.POST)
	// member = 폼 값, model = 화면 전달, session = 로그인 정보
	public String withdraw(MemberDTO member, Model model, HttpSession session) {

		// 탈퇴 시도 (아이디·비밀번호 틀리면 false)
		boolean ok = accountService.withdraw(member);

		// 실패하면
		if (!ok) {
			// 화면에 오류 메시지 전달
			model.addAttribute("error", "아이디 또는 비밀번호를 확인하세요.");
			// 회원탈퇴 화면 다시 보여주기
			return "withdraw";
		}

		// 세션 삭제 (로그인 상태도 함께 끝남)
		session.invalidate();

		// 로그인 화면으로 이동
		return "redirect:/login";
	}

}
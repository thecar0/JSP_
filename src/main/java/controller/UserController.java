package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.jsp.tagext.TryCatchFinally;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.User;
import service.UserService;
import service.UserserviceImpl;

@WebServlet("/user/*")
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	// log 객체
	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	
	// 요청에 대한 응답 데이터를 jsp 형태로 만들어 전송하는 역할
	private RequestDispatcher rdp;
	
	// 어떤 jsp 를 전송할지 경로
	private String destPage;
	
	// jsp <-> controller <-> service
	private UserService usv; // interface 로 생성
	
    public UserController() {
        usv = new UserserviceImpl(); // 구현 클래스 생성
    }

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// doGet / doPost 오는 메서드를 여기서 (service) 처리
				
		// request, response 한글깨짐 방지 인코딩 설정
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		// 동기식에서 보내는 응답객체의 contentType = "text/html; charset=UTF-8"
		response.setContentType("text/html; charset=UTF-8");
		
		// uri 경로
		String uri = request.getRequestURI();
		
		// path
		String path = uri.substring(uri.lastIndexOf("/")+1);
		log.info(">>> user path >> {}", path);
		
		switch(path) {
		case "register" :
			// 데이터 없는 페이지의 오픈
			destPage = "/member/register.jsp";
			rdpForward(request,response);
			break;
			
		case "insert" :
			try {
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				String email = request.getParameter("email");
				String phone = request.getParameter("phone");
							
				// DB로 등록할 객체
				User user = new User();
				user.setId(id);
				user.setPw(pw);
				user.setEmail(email);
				user.setPhone(phone);
							
				// boardService 해당 객체 전달
				int isOk = usv.insert(user);
							
				log.info(">>> insert {}", (isOk > 0) ? "성공" : "실패");
							
				destPage="/";
				response.sendRedirect(destPage);
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
						
			break;
			
		case "login":
			destPage = "/member/login.jsp";
			rdpForward(request,response);
			break;
			
		case "join":
			try {
				// 실제 로그인이 이루어지는 케이스
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				
				// 로그인 => 내 정보를 sesion 객체에 저장하는 것
				// user 테이블에서 id 와 pw 일치하는 User 객체를 리턴
				User loginUser = usv.getUser(new User(id,pw));
				
				log.info(">>> loginUser {}", loginUser);
				
				if(loginUser != null) {
					// 로그인 처리
					// session 객체에 저장
					HttpSession ses = request.getSession();
					ses.setAttribute("ses", loginUser); // ses 객체에 로그인 유지 정보 저장
					// 로그인 유지 시간
					ses.setMaxInactiveInterval(60*10); // 10분 (로그인 유지 시간 / 초단위)
					
					log.info(">>> ses {}", ses);
					destPage="/";
					response.sendRedirect(destPage);
					
				}else {
					// 로그인 객체가 없다면...
					// index.jsp 페이지로 메세지를 전송
					
					// redirect 에서는 request 
					destPage = "/?login_msg=notUser";
					response.sendRedirect(destPage);
				}
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			break;
			
		case "logout" :
			try {
				HttpSession ses = request.getSession();
				// lastlogin 기록 => 로그인 날짜 기록
				// id 가 필요 => ses 에 담아놓은 loginUser 객체에서 추출
				User loginUser = (User) ses.getAttribute("ses");
				int isOk = usv.lastloginUpdate(loginUser.getId());
				// ses 객체 삭제
				ses.removeAttribute("ses");
				// 세션 무효화 (끊기)
				ses.invalidate();
				
				destPage="/";
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
			
		case "modify" :
			destPage = "/member/modify.jsp";
			rdpForward(request,response);
			break;
			
		case "reset" :
			destPage = "/";
			response.sendRedirect(destPage);
			
			break;
			
		case "update":
			try {
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				String email = request.getParameter("email");
				String phone = request.getParameter("phone");
							
				User user = new User();
				user.setId(id);
				
				if (pw == null || pw.trim().isEmpty()) {
				    user.setPw(null); // mapper에서 조건 처리
				} else {
				    user.setPw(pw);
				}
				
				user.setEmail(email);
				user.setPhone(phone);
							
				// boardService 해당 객체 전달
				int isOk = usv.update(user);
							
				log.info(">>> update {}", (isOk > 0) ? "성공" : "실패");
							
				destPage="/";
				response.sendRedirect(destPage);
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
						
			break;
			
		case "delete" :
			try {
		        HttpSession ses = request.getSession(false);

		        if (ses == null || ses.getAttribute("ses") == null) {
		            response.sendRedirect("/login");
		            return;
		        }

		        User loginUser = (User) ses.getAttribute("ses");

		        int isOk = usv.deleteUser(loginUser.getId());
		        log.info(">>> delete {}", (isOk > 0) ? "성공" : "실패");

		        if(isOk >0) {
					ses.removeAttribute("ses");
					ses.invalidate();
					destPage= "/?delete_msg=OK";
					response.sendRedirect(destPage);
					
				}else {
					request.setAttribute("delete_msg", "Fail");
					destPage="/member/modify.jsp";
					rdpForward(request,response);
					
				}

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    break;
		}
	}

	private void rdpForward(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 처리가 완료된 응답객체를 보내기
		// RequestDispatcher  응답객체를 전달하는 역할  /  destPage값을 전달
		rdp = request.getRequestDispatcher(destPage);
		// 전송
		rdp.forward(request, response);
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		service(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		service(request, response);
	}

}

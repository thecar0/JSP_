package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import service.CommentService;
import service.CommentServiceImpl;

@WebServlet("/cmt/*")
public class CommentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(CommentController.class);
			
	// 비동기 방식의 요청을 하는 컨트롤러
	// 데이터를 요청한 곳으로 결과를 보냄 (페이지를 보내지 않음)
	// 객체 형태 (JSON), 또는 텍스트(String) 형태로 보냄
	// RequestDispatcher / destPage / setContentType => 필요 없음.
	
	// commentService => interface
	private CommentService csv;
	
    public CommentController() {
        csv = new CommentServiceImpl();
    }

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 모든 처리는 서비스에서 처리
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();
		log.info(">>> comment uri >> {}", uri);
		
		String path = uri.substring(uri.lastIndexOf("/")+1);
		
		switch(path){
		case "post":
			try {
				// 동기방식 => request.getParaviter("name"); // 파라미터 객체를 읽어들임.
				// 비동기 방식 => 파일 입출력 처럼 읽고(Reader) 쓰기(Writer)
				// request.getReader() / response.getWriter()
				
				BufferedReader br = request.getReader();
				
				// '{"bno": "317", "writer": "111", "contents": "1111"}'
				// string -> 객체 형태로 parser -> JSONObject
				// JSONObject => key:value => Comment 객체로 설정
				
				JSONParser parser = new JSONParser();
				JSONObject jsonobj = (JSONObject)parser.parse(br);
				log.info(">>> jsonobj >> {}", jsonobj);
				
				int bno = Integer.parseInt(jsonobj.get("bno").toString());
				String writer = jsonobj.get("writer").toString();
				String contents = jsonobj.get("contents").toString();
				
				Comment comment = new Comment();
				comment.setBno(bno);
				comment.setWriter(writer);
				comment.setContents(contents);
				
				int isOk = csv.insert(comment);
				
				log.info(">>> comment insert {}", (isOk > 0) ? "성공" : "실패");
				
				// 결과 보내기
				PrintWriter pw = response.getWriter();
				pw.print(isOk);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
			
			
		case "list":
			try {
				// bno 에 해당하는 리스트를 가져오기
				// /cmt/list?bno=373
				int bno = Integer.parseInt(request.getParameter("bno"));
				
				List<Comment> list = csv.getList(bno);
				log.info(">>> list >> {}", list);
				
				// [{...},{...},{...}]
				// JSONArray [] => add => JSONObject {...} put
				// List<Comment> => json 형식으로 변환
				JSONArray jsonArray = new JSONArray(); // [] => arrayList
				for(Comment c : list) {
					JSONObject obj = new JSONObject(); // {} map
					obj.put("cno", c.getCno());
					obj.put("bno", c.getBno());
					obj.put("writer", c.getWriter());
					obj.put("contents", c.getContents());
					obj.put("regdate", c.getRegdate());
					
					jsonArray.add(obj);
				}
				log.info(">>> json array >> {}", jsonArray);
				
				// 네트워크로 가는 데이터는 String 으로 반환해야 전송가능.
				String jsonData = jsonArray.toJSONString();
				PrintWriter pw = response.getWriter();
				pw.print(jsonData);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
			
		case "modify":
			try {
				BufferedReader br = request.getReader();
				JSONParser parser = new JSONParser();
				JSONObject jsonobj = (JSONObject)parser.parse(br);
				
				int cno = Integer.parseInt(jsonobj.get("cno").toString());
				String contents = jsonobj.get("contents").toString();
				
				Comment comment = new Comment();
				comment.setCno(cno);
				comment.setContents(contents);
				
				int isOk = csv.update(comment);
				
				log.info(">>> update {}", (isOk > 0) ? "성공" : "실패");
				PrintWriter pw = response.getWriter();
				pw.print(isOk);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
			
			
		case "delete":
		    try {
		        BufferedReader br = request.getReader();
		        JSONParser parser = new JSONParser();
		        JSONObject jsonobj = (JSONObject)parser.parse(br);

		        int cno = Integer.parseInt(jsonobj.get("cno").toString());
		        int bno = Integer.parseInt(request.getParameter("bno"));
		        
		        int isOk = csv.delete(cno);

		        log.info(">>> delete {}", (isOk > 0) ? "성공" : "실패");

		        PrintWriter pw = response.getWriter();
		        pw.print(isOk);

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    break;
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get 으로 들어오는 요청을 처리 => Service 를 호출하여 처리
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Post 으로 들어오는 요청을 처리 => Service 를 호출하여 처리
		doGet(request, response);
	}

}

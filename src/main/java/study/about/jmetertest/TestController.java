package study.about.jmetertest;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Controller
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);
    private final UserRepository userRepository;

    public TestController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 로그인 페이지 반환
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String loginProcess(@RequestParam String id, @RequestParam String pwd, Model model, HttpSession session) { // HttpSession 추가
        log.info("Login attempt for id: {}", id);

        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isPresent() && userOptional.get().getPwd().equals(pwd)) {
            log.info("Login successful for id: {}", id);

            // ▼ 바로 여기! 성공했을 때 사용자 ID를 세션에 저장합니다.
            session.setAttribute("loggedInUser", id);

            return "redirect:/a";
        } else {
            log.warn("Login failed for id: {}", id);
            model.addAttribute("error", "아이디 또는 비밀번호가 일치하지 않습니다.");
            return "login";
        }
    }

    // 테스트 대상 URL 1
    @GetMapping("/a")
    public String endpointA(HttpSession session, Model model) { // 리턴 타입을 String으로 변경, 파라미터 추가
        log.info("Request received for /a");

        // 세션에서 "loggedInUser" 라는 이름으로 저장된 값을 꺼냅니다.
        String userId = (String) session.getAttribute("loggedInUser");

        // 만약 세션에 사용자 정보가 없다면 (로그인하지 않고 접속했다면)
        if (userId == null) {
            log.warn("Access to /a denied. User not logged in.");
            return "redirect:/login"; // 로그인 페이지로 돌려보냅니다.
        }

        // 세션에 정보가 있다면, model에 담아서 a.html로 전달합니다.
        model.addAttribute("username", userId);
        log.info("User '{}' accessed /a", userId);

        return "a"; // a.html 파일을 보여줍니다.
    }

    // 테스트 대상 URL 2
    @GetMapping("/b")
    public String endpointB(HttpSession session, Model model) { // 리턴 타입을 String으로 변경, 파라미터 추가
        log.info("Request received for /b");

        // 세션에서 "loggedInUser" 라는 이름으로 저장된 값을 꺼냅니다.
        String userId = (String) session.getAttribute("loggedInUser");

        // 만약 세션에 사용자 정보가 없다면 (로그인하지 않고 접속했다면)
        if (userId == null) {
            log.warn("Access to /b denied. User not logged in.");
            return "redirect:/login"; // 로그인 페이지로 돌려보냅니다.
        }

        // 세션에 정보가 있다면, model에 담아서 a.html로 전달합니다.
        model.addAttribute("username", userId);
        log.info("User '{}' accessed /b", userId);

        return "b"; // b.html 파일을 보여줍니다.
    }

    // 테스트 대상 URL 3
    @GetMapping("/c")
    public String endpointC(HttpSession session, Model model) { // 리턴 타입을 String으로 변경, 파라미터 추가
        log.info("Request received for /c");

        // 세션에서 "loggedInUser" 라는 이름으로 저장된 값을 꺼냅니다.
        String userId = (String) session.getAttribute("loggedInUser");

        // 만약 세션에 사용자 정보가 없다면 (로그인하지 않고 접속했다면)
        if (userId == null) {
            log.warn("Access to /c denied. User not logged in.");
            return "redirect:/login"; // 로그인 페이지로 돌려보냅니다.
        }

        // 세션에 정보가 있다면, model에 담아서 a.html로 전달합니다.
        model.addAttribute("username", userId);
        log.info("User '{}' accessed /c", userId);

        return "c"; // a.html 파일을 보여줍니다.
    }
}

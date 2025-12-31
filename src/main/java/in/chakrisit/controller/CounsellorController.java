package in.chakrisit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.chakrisit.dto.DashboardResponseDto;
import in.chakrisit.entity.Counsellor;
import in.chakrisit.services.CounsellorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {
	
	@Autowired
	private CounsellorService counsellorService;
	
	@GetMapping("/")
	public String index(Model model) {
		
		Counsellor counsellor = new Counsellor();
		model.addAttribute("counsellor", counsellor);
		return "index";
	}
	
	@GetMapping("/register")
	public String register(Model model) {
		
		Counsellor counsellor = new Counsellor();
		model.addAttribute("counsellor", counsellor);
		return "register";
	}
	
	
	@PostMapping("/login")
	public String handleLogin(Counsellor counsellor, Model model, HttpServletRequest req) {
		Counsellor coun = counsellorService.login(counsellor.getEmail(), counsellor.getPwd());
		
		if(coun == null) {
			model.addAttribute("errMsg","Invalid Credentials");
			return "index";
		}else {
			HttpSession session = req.getSession();
			session.setAttribute("CID", coun.getCounsellorId());
			return "redirect:/dashboard";
		}
	}
	
	@PostMapping("/register")
	public String handleRegistration(Counsellor counsellor, Model model) {
		
		boolean register = counsellorService.register(counsellor);
		if(register) {
			model.addAttribute("sMsg","Registration is success");
		}else {
			model.addAttribute("errMsg","Registration is failed");
		}
		return "register";
	}
	
	@GetMapping("/dashboard")
	public String dashboard(Model model, HttpServletRequest req) {
		
		HttpSession session = req.getSession(false);
		
		Integer counsellerId = (Integer) session.getAttribute("CID");
		
		DashboardResponseDto dashboardInfoObj = counsellorService.getDashboardInfo(counsellerId);
		
		System.out.println("****************************************"+dashboardInfoObj.getOpenEnqs());
		model.addAttribute("dashboardInfoObj", dashboardInfoObj);
		
		return "dashboard";
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		session.invalidate();
		return "redirect:/";
	}
}

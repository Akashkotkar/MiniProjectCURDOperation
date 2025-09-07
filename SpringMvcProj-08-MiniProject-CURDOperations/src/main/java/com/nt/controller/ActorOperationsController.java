package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.service.IActorMgmtService;
import com.nt.vo.ActorVO;

import jakarta.servlet.http.HttpSession;

@Controller
public class ActorOperationsController {

	private final IActorMgmtService actorService;

	@Autowired
	public ActorOperationsController(IActorMgmtService actorService) {
		this.actorService = actorService;
	}
	
	@GetMapping("/")
	public String showHomePage() {
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showReport(Map<String,Object>map) {
		List<ActorVO> list=actorService.showAllActors();
		map.put("listVO", list);
		return "show_report";
	}
	
	@GetMapping("/register")
	public String showAddActorFormPage(@ModelAttribute("actor") ActorVO vo) {
		System.out.println("ActorOperationsController.showAddActorFormPage()");
		return "register_actor_form";
	}
	
	/* @PostMapping("/register")
	public String registerActor(RedirectAttributes attrs,
			@ModelAttribute("actor")ActorVO vo) {
		String msg=actorService.registerActor(vo);
		List<ActorVO> listVO=actorService.showAllActors();
		attrs.addFlashAttribute("resultMsg",msg);
		
		return"show_report";
	}
	*/
	@PostMapping("/register")
	public String registerActor(HttpSession ses,
			@ModelAttribute("actor")ActorVO vo) {
		System.out.println("ActorOperationsController.registerActor()");

		String msg=actorService.registerActor(vo);
		List<ActorVO> listVO=actorService.showAllActors();
		ses.setAttribute("resultMsg",msg);
		
		return"redirect:report";
}
	@GetMapping("/edit")
	// To show Edit Actor form page
	public String showEditActorFormPage(@RequestParam("no") int id,
	@ModelAttribute("actor") ActorVO vo) {
	//use service
	ActorVO vo1=actorService.showActorById(id);
	BeanUtils.copyProperties(vo1, vo);
	//return LVN
	return "edit_actor_form";
	}
	
	@PostMapping("/edit")
	public String editActor(@ModelAttribute("actor") ActorVO vo, RedirectAttributes attrs) {
	//use service
	String msg=actorService.updateActor(vo);
	//keep the results in model attributes
	attrs.addFlashAttribute("resultMsg", msg);
	//redirect the request
	return "redirect:report";
	}
	@GetMapping("/remove")
	public String removeActorById(@RequestParam ("no")int id,RedirectAttributes attrs ){
		try{
			String msg=actorService.deleteActor(id);
		attrs.addFlashAttribute("resultMsg",msg);
		return "redirect:report";
	}
	catch(Exception e) {
		attrs.addFlashAttribute("resultMsg",e.getMessage());
		return "redirect:report";
	}
}
}
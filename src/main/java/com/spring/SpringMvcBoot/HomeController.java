package com.spring.SpringMvcBoot;

import com.spring.SpringMvcBoot.model.Programmer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    @ModelAttribute
    public void modelData(Model m)
    {
        m.addAttribute("name","Programmers");
    }

    @RequestMapping("/")
    public String home()
    {
//        System.out.println("home page requested");
        return "index";
    }

    @RequestMapping("add")
//    public String add(HttpServletRequest req)
//    {
//        int i = Integer.parseInt(req.getParameter("num1"));
//        int j = Integer.parseInt(req.getParameter("num2"));
//        int num3 = i + j;
//        HttpSession session = req.getSession();
//        session.setAttribute("num3", num3);
//        return "result.jsp";
//    }

//    public String add(@RequestParam("num1") int i, @RequestParam("num2") int j,HttpSession session)
//    {
//        int num3 = i + j;
//        session.setAttribute("num3", num3);
//        return "result.jsp";
//    }

//    public ModelAndView add(@RequestParam("num1") int i, @RequestParam("num2") int j)
//    {
//        ModelAndView mv = new ModelAndView();
//        mv.setViewName("result");
//        int num3 = i + j;
//        mv.addObject("num3",num3);
//        return mv;
//    }

    public String add(@RequestParam("num1") int i, @RequestParam("num2") int j, Model m)
    {
        int num3 = i + j;
        m.addAttribute("num3",num3);
        return "result";
    }

//    @RequestMapping("/addProgrammer")
//    public String addProgrammer(@RequestParam("pid") int pid, @RequestParam("pname") String pname, Model m)
//    {
//        Programmer p = new Programmer();
//        p.setPid(pid);
//        p.setPname(pname);
//        m.addAttribute("programmer",p);
//        return "result";
//    }

//    @RequestMapping("/addProgrammer")
//    public String addProgrammer(@ModelAttribute("p1") Programmer p)
//    {
//        return "result";
//    }

    @GetMapping("getProgrammers")
    public String getProgrammers(Model m){
        List<Programmer> programmers = Arrays.asList(new Programmer(101, "Navin"), new Programmer(102, "Rose"));
        m.addAttribute("result",programmers);
        return "showProgrammers";
    }

    @PostMapping(value = "/addProgrammer")
    public String addProgrammer(@ModelAttribute("p1") Programmer p)
    {
        return "result";
    }
}

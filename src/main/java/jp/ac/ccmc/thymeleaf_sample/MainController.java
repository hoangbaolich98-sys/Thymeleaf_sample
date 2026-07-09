package jp.ac.ccmc.thymeleaf_sample;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    
    @GetMapping("/")
    public String showTopPage() {
        return "index";
    }

    @GetMapping("/item/{id}")
    public String showItemPage(){
        return "item";
    }


}


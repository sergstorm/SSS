package com.example.SSS.contr;

import com.example.SSS.domain.Message;
import com.example.SSS.repos.MessageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
public class MainController
{
    @Autowired
    private MessageRepo messageRepo;

    public MainController(MessageRepo messageRepo) {
        this.messageRepo = messageRepo;
    }

    @RequestMapping(value = "/greeting", method = RequestMethod.GET)
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String n, Model model) {
        model.addAttribute("namwswe", n);
        return "greeting";
    }

    @GetMapping("/")
    public String gretting(Model model)
    {
        //messageRepo.findAll();

        model.addAttribute("name","bjb");

        return "index";
    }
    @GetMapping("/main")
    public String main(Model model)
    {

        Iterable<Message> list = messageRepo.findAll();
       // System.out.println(list);
        model.addAttribute("mes",list);

        return "main";
    }
    @PostMapping("/main")
    public String getMes(@RequestParam String text, @RequestParam String teg, Model model)
    {

        Message message = new Message(text,teg);
        messageRepo.save(message);
        Iterable<Message> mes = messageRepo.findAll();
       // List<Message> messageList = mes;

        System.out.println("Message repo"+message.getText()+message.getTeg()+"MEs = "+mes);

        model.addAttribute("mes",mes);
      return "main";
    }
    @PostMapping("filter")
    public String filtr(@RequestParam String filter, Model model)
    {
        Iterable<Message> messages;
        if (filter!=null && !filter.isEmpty())
         messages = messageRepo.findByTeg(filter);
        else
         messages = messageRepo.findAll();

        model.addAttribute("mes",messages);
        return "main";
    }

}

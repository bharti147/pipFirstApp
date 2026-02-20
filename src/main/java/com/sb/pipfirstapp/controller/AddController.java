package com.sb.pipfirstapp.controller;
import com.sb.pipfirstapp.service.interfaces.AddService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RequiredArgsConstructor
@RestController
public class AddController {
//    field injection
//    @Autowired
//    private AddService addService;

//    constructor injection
//    private final AddService addService;
//    public AddController(AddService addService){
//        log.info("AddController constructor called  {}", this);
//        this.addService = addService;
//    }

    //USING LOMBOK ANNOTATION FOR CONSTRUCTOR INJECTION
    private final AddService addService;
    private final ApplicationContext applicationContext;





    @GetMapping("/add")
    public int add (@RequestParam int val1, @RequestParam int val2){

        log.info("AddController add method called with val1: {} and val2: {}", val1, val2);
        log.info("AddController instance: {}", this);

        try{
            throw new Exception("This is a test exception in to print stack trace");
        }
        catch (Exception e){
            log.error("An error occured", e);
        }


        int result = addService.add(val1, val2);
        return result;
    }

    @PostConstruct
    public void init(){
//        log.info("AddController PostConstruct method called  {}", this);
        log.info("AddController PostConstruct method called  {}", applicationContext);

        //use applicationcontext to get allthe bean names in the application context container
        String[] beanNames = applicationContext.getBeanDefinitionNames();
        for(String beanName : beanNames ){
            log.info("Bean name : {}", beanName);
        }
        log.info("AddController PostConstruct method completed-----------------");
    }
}

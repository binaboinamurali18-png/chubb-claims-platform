package com.chubb.apac.api;
import com.chubb.apac.service.DashboardService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {
 private final DashboardService service;
 public DashboardController(DashboardService service){this.service=service;}
 @GetMapping("/summary") public Map<String,Object> summary(){return service.summary();}
}

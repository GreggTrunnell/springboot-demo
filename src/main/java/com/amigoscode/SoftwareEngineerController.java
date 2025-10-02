package com.amigoscode;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("software-engineers")
public class SoftwareEngineerController {

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
       return List.of(
               new SoftwareEngineer(
                       1,
                       "james",
                       "react, js, spring"
               ),
               new SoftwareEngineer(
                       2,
                       "Gregg",
                       "nothing, node, spring"
               )
       );
    }
}

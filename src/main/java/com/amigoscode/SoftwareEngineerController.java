package com.amigoscode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;
    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService, SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerService = softwareEngineerService;
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
       return softwareEngineerService.getAllSoftwareEngineers();
    }

    @GetMapping("{id}")
    public List<SoftwareEngineer> getEngineersById(
            @PathVariable Integer id
    ) {
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @PostMapping
    public void addSoftwareEngineer(
    //we want to post into a json object
            @RequestBody SoftwareEngineer softwareEngineer) {
        //this will invoke the repository
        softwareEngineerRepository.save(softwareEngineer);
    }
}

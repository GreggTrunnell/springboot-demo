package com.amigoscode;
import org.springframework.stereotype.Service;
import java.util.List;

//this annotation basically makes this class available as a bean
@Service

//this class will handle all the business logic
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public SoftwareEngineer getSoftwareEngineersById(Integer id) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(()-> new IllegalStateException(
                        id + " not found!"
                ));
    }
}

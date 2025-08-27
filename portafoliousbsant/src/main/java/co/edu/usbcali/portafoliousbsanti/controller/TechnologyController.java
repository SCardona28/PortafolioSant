package co.edu.usbcali.portafoliousbsek.controller;

import co.edu.usbcali.portafoliousbsek.domain.Technology;
import co.edu.usbcali.portafoliousbsek.dto.TechnologyResponseDTO;
import co.edu.usbcali.portafoliousbsek.mapper.TechnologyMapper;
import co.edu.usbcali.portafoliousbsek.repository.TechnologyRepository;
import co.edu.usbcali.portafoliousbsek.service.TechnologyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/technologies")
@RestController
@RequiredArgsConstructor
public class TechnologyController {

    private final TechnologyService technologyService;

    @GetMapping("/ping")
    String ping(){
        return "pong";
    }

    //Método para obtener todas las tecnologias
    @GetMapping("/all")
    List<TechnologyResponseDTO> getAll() {
        return technologyService.getTechnologies();
    }

    //Método para obtener el nombre de la tecnología por Id
    @GetMapping("/byId/{id}")
    String findNameTechnologyById(@PathVariable Integer id){
        return technologyService.findNameTechnologyById(id);
    }

    //Método para obtener la tecnología por Id
    @GetMapping("/id/{id}")
    ResponseEntity<TechnologyResponseDTO> findById(@PathVariable Integer id){
        TechnologyResponseDTO response = technologyService.findTechnologyById(id);
        if(response==null){
            return ResponseEntity.notFound().build();
        }
       return ResponseEntity.ok(response);
    }
}

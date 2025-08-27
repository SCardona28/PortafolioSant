package co.edu.usbcali.portafoliousbsek.service;

import co.edu.usbcali.portafoliousbsek.dto.TechnologyResponseDTO;

import java.util.List;

public interface TechnologyService {

    List<TechnologyResponseDTO> getTechnologies();

    String findNameTechnologyById(Integer id);

    TechnologyResponseDTO findTechnologyById(Integer id);
}

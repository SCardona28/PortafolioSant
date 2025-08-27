package co.edu.usbcali.portafoliousbsek.service;

import co.edu.usbcali.portafoliousbsek.domain.Technology;
import co.edu.usbcali.portafoliousbsek.dto.TechnologyResponseDTO;
import co.edu.usbcali.portafoliousbsek.mapper.TechnologyMapper;
import co.edu.usbcali.portafoliousbsek.repository.TechnologyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TechnologyServiceImpl implements TechnologyService {

    private final TechnologyRepository technologyRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TechnologyResponseDTO> getTechnologies() {
        List<Technology> technologies = technologyRepository.findAll();
        List<TechnologyResponseDTO> responseDTOs = TechnologyMapper.domainListToTechnologyResponseDTOList(technologies);
        return responseDTOs;
    }

    @Override
    @Transactional(readOnly = true)
    public String findNameTechnologyById(Integer id) {
        Optional<Technology> technologyOptional = technologyRepository.findById(id);
        if(technologyOptional.isPresent()){
            return technologyOptional.get().getName();
        }
        return "Not found";
    }

    @Override
    @Transactional(readOnly = true)
    public TechnologyResponseDTO findTechnologyById(Integer id) {
        //Technology technology = technologyRepository.getReferenceById(id);
        Optional<Technology> technologyOptional = technologyRepository.findById(id);
        if(technologyOptional.isPresent()){
            TechnologyResponseDTO response = TechnologyMapper
                    .domainToTechnologyResponseDTO(technologyOptional.get());
            return response;
        }
        return null;
    }
}

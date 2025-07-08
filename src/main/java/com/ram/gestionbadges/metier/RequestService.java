package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Request;
import com.ram.gestionbadges.dao.repositories.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    public List<Request> getRequestsByEmployeeId(Long employeeId) {
        return requestRepository.findByEmployeeId(employeeId);
    }

    public Request submitRequest(Request request) {
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }
}

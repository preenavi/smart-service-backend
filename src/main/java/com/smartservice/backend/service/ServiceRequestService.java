package com.smartservice.backend.service;

import com.smartservice.backend.model.ServiceRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceRequestService {

    private final List<ServiceRequest> requests = new ArrayList<>();

    public List<ServiceRequest> getAllRequests() {
        return requests;
    }

    public ServiceRequest createRequest(ServiceRequest request) {
        request.setStatus("OPEN");
        requests.add(request);
        return request;
    }

    public ServiceRequest updateStatus(Long id, String status) {
        for (ServiceRequest req : requests) {
            if (req.getId().equals(id)) {
                req.setStatus(status);
                return req;
            }
        }
        return null;
    }
}

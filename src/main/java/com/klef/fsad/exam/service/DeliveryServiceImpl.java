package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository repo;

    public Delivery addDelivery(Delivery delivery) {
        return repo.save(delivery);
    }

    public String deleteDelivery(int id) {
        if(repo.existsById(id)) {
            repo.deleteById(id);
            return "Deleted Successfully";
        }
        return "ID Not Found";
    }
}

package com.pos.axispos.Services.Business;

import com.pos.axispos.Entities.Business;
import com.pos.axispos.Repositories.BusinessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BusinessServiceImpl implements IBusinessService {
    
    @Autowired
    private BusinessRepository businessRepository;
    
    @Override
    public Business createBusiness(Business business) {
        return businessRepository.save(business);
    }

    @Override
    public Optional<Business> getBusinessById(Long id) {
        return businessRepository.findById(id);
    }


    @Override
    public Optional<Business> deleteBussiness(Long id) {
        return Optional.empty();
    }
}

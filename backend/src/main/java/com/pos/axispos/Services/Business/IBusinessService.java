package com.pos.axispos.Services.Business;

import com.pos.axispos.Entities.Business;

import java.util.Optional;

public interface IBusinessService {
    Business createBusiness(Business business);
    Optional<Business> getBusinessById(Long id);
    Optional<Business> deleteBussiness(Long id);
}

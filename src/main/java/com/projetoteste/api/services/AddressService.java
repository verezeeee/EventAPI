package com.projetoteste.api.services;

import com.projetoteste.api.domain.address.Address;
import com.projetoteste.api.domain.event.Event;
import com.projetoteste.api.domain.event.EventRequestDTO;
import com.projetoteste.api.repositories.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public void createAddress(EventRequestDTO data, Event event) {
        Address address = new Address();
        address.setCity(data.city());
        address.setUf(data.state());
        address.setEvent(event);

        addressRepository.save(address);
    }
}

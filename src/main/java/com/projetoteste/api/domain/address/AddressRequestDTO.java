package com.projetoteste.api.domain.address;

import com.projetoteste.api.domain.event.Event;

public record AddressRequestDTO(
   String city,
   String state,
   Event event
) {}

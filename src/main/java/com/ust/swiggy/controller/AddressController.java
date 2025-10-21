package com.ust.swiggy.controller;

import com.ust.swiggy.service.AddressService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    public AddressService adrsev;

    public AddressController(AddressService adrsev) {
        this.adrsev = adrsev;
    }


}

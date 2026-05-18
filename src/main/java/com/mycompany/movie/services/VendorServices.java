package com.mycompany.movie.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mycompany.movie.domain.Vendor;
import com.mycompany.movie.repositories.VendorRepository;

@Service
public class VendorServices {

    // inicializacion del servicio de vendor, se encarga de la logica de negocio relacionada con los vendors
    private final VendorRepository vendorRepository;

    public VendorServices(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }


    //Funncion para obetenr una lista de vendors, utilizando el metodo findAll() del objeto vendorRepository
    public List<Vendor> findVendors() {
        return vendorRepository.findAll();
    }

}

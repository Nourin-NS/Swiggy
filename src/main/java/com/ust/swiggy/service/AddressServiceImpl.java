package com.ust.swiggy.service;

import com.ust.swiggy.dto.Address;
import com.ust.swiggy.exception.DuplicateErrorException;
import com.ust.swiggy.exception.NoEntriesException;
import com.ust.swiggy.exception.NoEntryException;
import com.ust.swiggy.repository.AddressRepo;

import java.util.Optional;
import java.util.Set;

public class AddressServiceImpl implements AddressService{

    private Set<Address> addressBook = null;
    private final AddressRepo addrepo;

    public AddressServiceImpl(AddressRepo addrepo) {
        this.addrepo = addrepo;
    }

    @Override
    public boolean addAddress(Address address) throws DuplicateErrorException,NullPointerException {
        final String METHOD_NAME = "addAddress";
        System.out.println("Method Invoked:" + this.getClass().getName() + ":" + METHOD_NAME + ":" + address);
        if (address == null) {
            throw new NullPointerException("Address Reference Is Null");
        }
        boolean addAddressFlag = addressBook.add(address);
        if (!addAddressFlag) {
            throw new DuplicateErrorException("Address Might Be Duplicated !!! Have A Look Into");
        }
        System.out.println("Method Response:" + this.getClass().getName() + ":" + addAddressFlag);
        return addAddressFlag;
    }

    @Override
    public boolean removeAddress(String firstName) throws NoEntriesException, NoEntryException,NullPointerException {
        final String METHOD_NAME = "removeAddress";
        System.out.println("Method Invoked:" + this.getClass().getName() + ":" + METHOD_NAME + ":" + firstName);

        // Check for null or empty firstName
        Optional.ofNullable(firstName).filter(name -> !name.isEmpty())
                .orElseThrow(() -> new NullPointerException("Address Reference Is Null"));

        // Check if the addressBook is empty
        if (addressBook.isEmpty()) {
            throw new NoEntriesException("No Entries So Far In The Address Book!!!");
        }

        // Remove the address if found
        boolean addressRemoveFlag = addressBook.removeIf(address -> firstName.equals(address.getFirstName()));

        if (!addressRemoveFlag) {
            throw new NoEntryException("First Name Either Null||Empty||Blank Do Check!!!" + firstName);
        }

        System.out.println("Method Response:" + this.getClass().getName() + ":" + addressRemoveFlag);
        return addressRemoveFlag;
    }
}

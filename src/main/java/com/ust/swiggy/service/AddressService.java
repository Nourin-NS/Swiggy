package com.ust.swiggy.service;

import com.ust.swiggy.dto.Address;
import com.ust.swiggy.exception.DuplicateErrorException;
import com.ust.swiggy.exception.NoEntriesException;
import com.ust.swiggy.exception.NoEntryException;

public interface AddressService {
    public abstract boolean addAddress(final Address address)
            throws DuplicateErrorException,NullPointerException;

    public abstract boolean removeAddress(final String firstName)
            throws NoEntriesException, NoEntryException,NullPointerException;
}

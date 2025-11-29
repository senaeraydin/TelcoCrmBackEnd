package com.etiya.searchservice.service;

import com.etiya.searchservice.domain.*;

import java.util.List;

public interface CustomerSearchService {
    void add(CustomerSearch customerSearch);
    List<CustomerSearch> findAll();
    void delete(String id);

    // Address ops
    void addAddress(Address address);
    void updateAddress(Address address);
    void deleteAddress(Address address);

    List<CustomerSearch> searchAllFields(String keyword);
    List<CustomerSearch> firstNameMatch(String firstName);
    List<CustomerSearch> nationalIdTerm(String keyword);
    List<CustomerSearch> fuzzyTerm(String keyword);
    List<CustomerSearch> filterSurnameWithCitiesBool(String firstName, String cityName);
    List<CustomerSearch> findByBirthYearRange(String startYear, String endYear);

    void addContactMedium(ContactMedium contactMedium);
    void updateContactMedium(ContactMedium contactMedium);
    void deleteContactMedium(ContactMedium contactMedium);

    void addOrder(Order order);

    //public List<CustomerSearch> searchDynamic(CustomerSearch request);
    List<CustomerSearch> searchDynamic(
            String id,
            String customerNumber,
            String nationalId,
            String firstName,
            String middleName,
            String lastName,
            String value,
            int page, int size, String orderId
    );

    void updateCustomer(CustomerSearch customerSearch);

    void sofDeleteAddress(Address address);
    void softDeleteContactMedium(ContactMedium contactMedium);
    void softDeleteCustomer(CustomerSearch customerSearch);

    void addBillingAccount(BillingAccount billingAccount);
    void updateBillingAccount(BillingAccount billingAccount);

    void sofDeleteBillingAccount(BillingAccount billingAccount);
}

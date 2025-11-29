package com.etiya.customerservice.service.rules;


import com.etiya.common.crosscuttingconcerns.exceptions.types.BusinessException;
import com.etiya.common.localization.LocalizationService;
import com.etiya.customerservice.domain.entities.Address;
import com.etiya.customerservice.repository.AddressRepository;
import com.etiya.customerservice.service.messages.Messages;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AddressBusinessRules {
    private final AddressRepository addressRepository;
    private final LocalizationService localizationService;

    public AddressBusinessRules(AddressRepository addressRepository,  LocalizationService localizationService) {
        this.addressRepository = addressRepository;
        this.localizationService = localizationService;
    }

//    public void checkIfAddressExists(int id) {
//        if(addressRepository.existsById(id)){
//            throw new BusinessException("Address with id " + id + " doesnt exists");
//        }
//    }

    public void checkIfBillingAccountExists(UUID id) {
        Address address = addressRepository.findById(id).orElseThrow(() -> new BusinessException(localizationService.getMessage(Messages.AddressIdDoesntExist)));
        if (!address.billingAccounts.isEmpty()) {
            throw new BusinessException(localizationService.getMessage(Messages.AddressMustHaveBillingAccount));
        }
    }

    public void checkIfCustomerAlreadyHasDefaultAddress(UUID customerId) {
        boolean exists = addressRepository.existsByCustomerIdAndIsDefaultTrue(customerId);
        if (exists) {
            throw new BusinessException("There is already default value for address"
            );
        }
    }

    public void handleDefaultAddressChange(Address addressToUpdate) {

        // Eğer bu adres default yapılmayacaksa kural çalışmasın
        if (!addressToUpdate.isDefault()) {
            return;
        }

        UUID customerId = addressToUpdate.getCustomer().getId();

        // Müşterinin şu anki default adresini bul
        Optional<Address> existingDefault =
                addressRepository.findByCustomerIdAndIsDefaultTrue(customerId);

        // Eğer default adres yoksa -> sorun yok
        if (existingDefault.isEmpty()) {
            return;
        }

        Address currentDefault = existingDefault.get();

        // Zaten update edilen adres mevcut default ise -> bir şey yapmaya gerek yok
        if (currentDefault.getId().equals(addressToUpdate.getId())) {
            return;
        }

        // Farklı bir adres default yapılmış → eski default'un default'unu kaldır
        currentDefault.setDefault(false);
        addressRepository.save(currentDefault);
    }

}



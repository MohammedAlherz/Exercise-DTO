package com.example.schoolmanagement.Service;

import com.example.schoolmanagement.Api.ApiException;
import com.example.schoolmanagement.DTO.AddressClassDTO;
import com.example.schoolmanagement.Model.AddressClass;
import com.example.schoolmanagement.Model.TeacherClass;
import com.example.schoolmanagement.Repository.AddressClassRepository;
import com.example.schoolmanagement.Repository.TeacherClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressClassService {
    private final AddressClassRepository addressClassRepository;
    private final TeacherClassRepository teacherClassRepository;

    public List<AddressClass> getAllAddresses() {
        return addressClassRepository.findAll();
    }

    public void addAddress(AddressClassDTO addressClassDTO){
        TeacherClass teacherClass = teacherClassRepository.getTeacherClassById(addressClassDTO.getTeacherId());

        if (teacherClass == null) {
            throw new ApiException("Teacher not found");
        }
        AddressClass addressClass = new AddressClass(null, addressClassDTO.getArea(),addressClassDTO.getStreet(),addressClassDTO.getBuildingNumber(),teacherClass);

        addressClassRepository.save(addressClass);
    }

    public void updateAddress(AddressClassDTO addressClassDTO) {
        AddressClass addressClass = addressClassRepository.getAddressClassById(addressClassDTO.getTeacherId());

        if (addressClass == null) {
            throw new ApiException("Address not found");
        }

        addressClass.setArea(addressClassDTO.getArea());
        addressClass.setStreet(addressClassDTO.getStreet());
        addressClass.setBuildingNumber(addressClassDTO.getBuildingNumber());

        addressClassRepository.save(addressClass);
    }
    public void deleteAddress(Integer id) {
        AddressClass addressClass = addressClassRepository.getAddressClassById(id);
        if (addressClass == null) {
            throw new ApiException("Address not found");
        }
        addressClassRepository.delete(addressClass);
    }
}

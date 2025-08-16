package com.example.schoolmanagement.Repository;

import com.example.schoolmanagement.Model.AddressClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressClassRepository extends JpaRepository<AddressClass, Integer> {
    AddressClass getAddressClassById(Integer id);
}

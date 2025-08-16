package com.example.schoolmanagement.Controller;

import com.example.schoolmanagement.Api.ApiResponse;
import com.example.schoolmanagement.DTO.AddressClassDTO;
import com.example.schoolmanagement.Service.AddressClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address-class")
@RequiredArgsConstructor
public class AddressClassController {
    private final AddressClassService addressClassService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAddressClasses() {
        return ResponseEntity.status(200).body(addressClassService.getAllAddresses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAddressClass(@Valid @RequestBody AddressClassDTO addressClassDTO){
        addressClassService.addAddress(addressClassDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Address class added successfully"));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateAddressClass(@Valid @RequestBody AddressClassDTO addressClassDTO) {
        addressClassService.updateAddress(addressClassDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Address class updated successfully"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAddressClass(@PathVariable Integer id) {
        addressClassService.deleteAddress(id);
        return ResponseEntity.status(200).body(new ApiResponse("Address class deleted successfully"));
    }
}

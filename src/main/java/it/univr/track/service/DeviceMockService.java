package it.univr.track.service;

import it.univr.track.entity.Device;
import it.univr.track.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Mock service per Device - simula le funzionalità del blocco 2 (gestione devices)
 * che verrà implementato da un altro gruppo
 */
@Service
public class DeviceMockService {

    @Autowired
    private DeviceRepository deviceRepository;


    public Device getDeviceById(Long deviceId) {
        Optional<Device> device = deviceRepository.findById(deviceId);
        return device.orElse(null);
    }

    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    public List<Device> getAvailableDevices() {
        // Restituisce solo i device non associati a spedizioni
        List<Device> allDevices = deviceRepository.findAll();
        List<Device> available = new ArrayList<>();
        for (Device device : allDevices) {
            if (device.getShipment() == null) {
                available.add(device);
            }
        }
        return available;
    }
    
    public Device saveDevice(Device device) {
        return deviceRepository.save(device);
    }
}


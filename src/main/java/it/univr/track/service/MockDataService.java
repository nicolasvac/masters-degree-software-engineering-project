package it.univr.track.service;

import it.univr.track.entity.Customer;
import it.univr.track.entity.Device;
import it.univr.track.entity.Product;
import it.univr.track.entity.Shipment;
import it.univr.track.entity.ShipmentProduct;
import it.univr.track.entity.enumeration.DeviceStatus;
import it.univr.track.entity.enumeration.ShipmentStatus;
import it.univr.track.repository.CustomerRepository;
import it.univr.track.repository.DeviceRepository;
import it.univr.track.repository.ProductRepository;
import it.univr.track.repository.ShipmentProductRepository;
import it.univr.track.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.List;

/**
 * Servizio per inizializzare i dati mock di clienti e prodotti
 */
@Service
public class MockDataService {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private DeviceRepository deviceRepository;
    
    @Autowired
    private ShipmentRepository shipmentRepository;
    
    @Autowired
    private ShipmentProductRepository shipmentProductRepository;

    @PostConstruct
    public void init() {
        initCustomers();
        initProducts();
        initDevices();
        initShipments();
    }

    private void initCustomers() {
        if (customerRepository.count() == 0) {
            // 10 clienti mockati
            customerRepository.save(new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario.rossi@email.it"));
            customerRepository.save(new Customer("Luigi Bianchi", "Via Garibaldi 15", "Roma", "06-2345678", "luigi.bianchi@email.it"));
            customerRepository.save(new Customer("Giuseppe Verdi", "Corso Italia 22", "Torino", "011-3456789", "giuseppe.verdi@email.it"));
            customerRepository.save(new Customer("Anna Ferrari", "Via Dante 8", "Firenze", "055-4567890", "anna.ferrari@email.it"));
            customerRepository.save(new Customer("Paolo Romano", "Piazza Duomo 3", "Napoli", "081-5678901", "paolo.romano@email.it"));
            customerRepository.save(new Customer("Maria Esposito", "Via Nazionale 45", "Bologna", "051-6789012", "maria.esposito@email.it"));
            customerRepository.save(new Customer("Francesco Colombo", "Corso Vittorio Emanuele 12", "Palermo", "091-7890123", "francesco.colombo@email.it"));
            customerRepository.save(new Customer("Laura Ricci", "Via Mazzini 7", "Genova", "010-8901234", "laura.ricci@email.it"));
            customerRepository.save(new Customer("Marco Marino", "Via Cavour 33", "Venezia", "041-9012345", "marco.marino@email.it"));
            customerRepository.save(new Customer("Sara Greco", "Via Verdi 19", "Bari", "080-0123456", "sara.greco@email.it"));
        }
    }

    private void initProducts() {
        if (productRepository.count() == 0) {
            // 30 prodotti mockati
            productRepository.save(new Product("PROD001", "Laptop HP Pavilion", "Computer portatile 15.6 pollici"));
            productRepository.save(new Product("PROD002", "Mouse Logitech MX Master", "Mouse wireless ergonomico"));
            productRepository.save(new Product("PROD003", "Tastiera Meccanica Corsair", "Tastiera gaming RGB"));
            productRepository.save(new Product("PROD004", "Monitor Samsung 27 pollici", "Monitor 4K UHD"));
            productRepository.save(new Product("PROD005", "Webcam Logitech C920", "Webcam Full HD"));
            productRepository.save(new Product("PROD006", "Cuffie Sony WH-1000XM4", "Cuffie wireless noise cancelling"));
            productRepository.save(new Product("PROD007", "Smartphone Samsung Galaxy", "Smartphone Android 128GB"));
            productRepository.save(new Product("PROD008", "Tablet iPad Pro", "Tablet Apple 11 pollici"));
            productRepository.save(new Product("PROD009", "Smartwatch Apple Watch", "Orologio intelligente"));
            productRepository.save(new Product("PROD010", "Auricolari AirPods Pro", "Auricolari wireless Apple"));
            productRepository.save(new Product("PROD011", "Stampante Epson EcoTank", "Stampante multifunzione"));
            productRepository.save(new Product("PROD012", "Scanner Canon CanoScan", "Scanner documenti A4"));
            productRepository.save(new Product("PROD013", "Hard Disk Esterno Seagate", "HDD 2TB USB 3.0"));
            productRepository.save(new Product("PROD014", "SSD Samsung 1TB", "SSD NVMe M.2"));
            productRepository.save(new Product("PROD015", "Router WiFi TP-Link", "Router WiFi 6"));
            productRepository.save(new Product("PROD016", "Switch Ethernet Netgear", "Switch 8 porte"));
            productRepository.save(new Product("PROD017", "Cavo HDMI 2.1", "Cavo HDMI 2 metri"));
            productRepository.save(new Product("PROD018", "Hub USB-C", "Hub multiporta USB-C"));
            productRepository.save(new Product("PROD019", "Power Bank Anker", "Power bank 20000mAh"));
            productRepository.save(new Product("PROD020", "Caricatore Wireless", "Caricatore wireless 15W"));
            productRepository.save(new Product("PROD021", "Lampada LED Philips", "Lampada LED dimmerabile"));
            productRepository.save(new Product("PROD022", "Ventilatore Dyson", "Ventilatore senza pale"));
            productRepository.save(new Product("PROD023", "Aspirapolvere Robot", "Aspirapolvere robotizzato"));
            productRepository.save(new Product("PROD024", "Macchina Caffè Nespresso", "Macchina caffè a capsule"));
            productRepository.save(new Product("PROD025", "Friggitrice ad Aria", "Friggitrice ad aria calda"));
            productRepository.save(new Product("PROD026", "Bilancia Digitale", "Bilancia digitale da cucina"));
            productRepository.save(new Product("PROD027", "Mixer Planetario", "Mixer planetario 5 litri"));
            productRepository.save(new Product("PROD028", "Borsa Termica", "Borsa termica 20 litri"));
            productRepository.save(new Product("PROD029", "Set Pentole Antiaderenti", "Set 5 pentole"));
            productRepository.save(new Product("PROD030", "Coltello Chef Professionale", "Coltello chef 20cm"));
        }
    }
    
    private void initDevices() {
        if (deviceRepository.count() == 0) {
            // Inizializza alcuni device mock nel database se non esistono già
            for (int i = 1; i <= 10; i++) {
                Device device = new Device(DeviceStatus.READY);
                deviceRepository.save(device);
            }
        }
    }
    
    private void initShipments() {
        if (shipmentRepository.count() == 0) {
            List<Customer> customers = customerRepository.findAll();
            List<Product> products = productRepository.findAll();
            List<Device> devices = deviceRepository.findAll();
            
            if (customers.isEmpty() || products.isEmpty()) {
                return; // Non creare spedizioni se non ci sono clienti o prodotti
            }
            
            LocalDate today = LocalDate.now();
            
            // Spedizione 1: Da consegnare, senza device
            Shipment shipment1 = new Shipment(
                customers.get(0),
                "Via Garibaldi 25, 20121 Milano",
                today.plusDays(2),
                "Consegna urgente richiesta"
            );
            shipment1.setStatus(ShipmentStatus.TO_DELIVER);
            shipment1 = shipmentRepository.save(shipment1);
            shipmentProductRepository.save(new ShipmentProduct(shipment1, products.get(0), 1)); // Laptop
            shipmentProductRepository.save(new ShipmentProduct(shipment1, products.get(1), 1)); // Mouse
            
            // Spedizione 2: Da consegnare, con device e tracking attivo
            Shipment shipment2 = new Shipment(
                customers.get(1),
                "Corso Vittorio Emanuele 45, 00186 Roma",
                today.plusDays(1),
                "Fragile - maneggiare con cura"
            );
            shipment2.setStatus(ShipmentStatus.TO_DELIVER);
            shipment2.setTrackingActive(true);
            shipment2 = shipmentRepository.save(shipment2);
            if (!devices.isEmpty()) {
                Device device2 = devices.get(0);
                device2.setShipment(shipment2);
                device2.setStatus(DeviceStatus.IN_USE);
                deviceRepository.save(device2);
            }
            shipmentProductRepository.save(new ShipmentProduct(shipment2, products.get(6), 2)); // Smartphone
            shipmentProductRepository.save(new ShipmentProduct(shipment2, products.get(9), 1)); // AirPods
            
            // Spedizione 3: Da consegnare oggi, senza device
            Shipment shipment3 = new Shipment(
                customers.get(2),
                "Via Roma 12, 10121 Torino",
                today,
                null
            );
            shipment3.setStatus(ShipmentStatus.TO_DELIVER);
            shipment3 = shipmentRepository.save(shipment3);
            shipmentProductRepository.save(new ShipmentProduct(shipment3, products.get(3), 1)); // Monitor
            shipmentProductRepository.save(new ShipmentProduct(shipment3, products.get(2), 1)); // Tastiera
            shipmentProductRepository.save(new ShipmentProduct(shipment3, products.get(1), 1)); // Mouse
            
            // Spedizione 4: Da consegnare, con device e tracking attivo
            Shipment shipment4 = new Shipment(
                customers.get(3),
                "Piazza della Signoria 8, 50122 Firenze",
                today.plusDays(3),
                "Consegna in orario lavorativo"
            );
            shipment4.setStatus(ShipmentStatus.TO_DELIVER);
            shipment4.setTrackingActive(true);
            shipment4 = shipmentRepository.save(shipment4);
            if (devices.size() > 1) {
                Device device4 = devices.get(1);
                device4.setShipment(shipment4);
                device4.setStatus(DeviceStatus.IN_USE);
                deviceRepository.save(device4);
            }
            shipmentProductRepository.save(new ShipmentProduct(shipment4, products.get(7), 1)); // iPad
            shipmentProductRepository.save(new ShipmentProduct(shipment4, products.get(8), 1)); // Apple Watch
            
            // Spedizione 5: Da consegnare, con device e tracking attivo
            Shipment shipment5 = new Shipment(
                customers.get(4),
                "Via Toledo 15, 80134 Napoli",
                today.plusDays(1),
                "Richiesta consegna al piano"
            );
            shipment5.setStatus(ShipmentStatus.TO_DELIVER);
            shipment5.setTrackingActive(true);
            shipment5 = shipmentRepository.save(shipment5);
            if (devices.size() > 2) {
                Device device5 = devices.get(2);
                device5.setShipment(shipment5);
                device5.setStatus(DeviceStatus.IN_USE);
                deviceRepository.save(device5);
            }
            shipmentProductRepository.save(new ShipmentProduct(shipment5, products.get(10), 1)); // Stampante
            shipmentProductRepository.save(new ShipmentProduct(shipment5, products.get(11), 1)); // Scanner
            
            // Spedizione 6: Da consegnare, senza device
            Shipment shipment6 = new Shipment(
                customers.get(5),
                "Via dell'Indipendenza 12, 40121 Bologna",
                today.plusDays(4),
                null
            );
            shipment6.setStatus(ShipmentStatus.TO_DELIVER);
            shipment6 = shipmentRepository.save(shipment6);
            shipmentProductRepository.save(new ShipmentProduct(shipment6, products.get(12), 2)); // Hard Disk
            shipmentProductRepository.save(new ShipmentProduct(shipment6, products.get(13), 1)); // SSD
            
            // Spedizione 7: Da consegnare, senza device
            Shipment shipment7 = new Shipment(
                customers.get(6),
                "Via Maqueda 45, 90133 Palermo",
                today.plusDays(2),
                "Consegna solo in mattinata"
            );
            shipment7.setStatus(ShipmentStatus.TO_DELIVER);
            shipment7 = shipmentRepository.save(shipment7);
            shipmentProductRepository.save(new ShipmentProduct(shipment7, products.get(5), 1)); // Cuffie Sony
            shipmentProductRepository.save(new ShipmentProduct(shipment7, products.get(4), 1)); // Webcam
            
            // Spedizione 8: Consegnata, con device decommissionato
            Shipment shipment8 = new Shipment(
                customers.get(7),
                "Via Mazzini 7, 16121 Genova",
                today.minusDays(5),
                null
            );
            shipment8.setStatus(ShipmentStatus.DELIVERED);
            shipment8.setDeliveryDate(today.minusDays(2));
            shipment8.setTrackingActive(false);
            shipment8 = shipmentRepository.save(shipment8);
            if (devices.size() > 3) {
                Device device8 = devices.get(3);
                device8.setShipment(shipment8);
                device8.setStatus(DeviceStatus.IN_USE);
                deviceRepository.save(device8);
                // Decommissioning: riporta il device a READY
                device8.setShipment(null);
                device8.setStatus(DeviceStatus.READY);
                deviceRepository.save(device8);
            }
            shipmentProductRepository.save(new ShipmentProduct(shipment8, products.get(14), 1)); // SSD
            shipmentProductRepository.save(new ShipmentProduct(shipment8, products.get(15), 1)); // Router
            
            // Spedizione 9: Consegnata, senza device
            Shipment shipment9 = new Shipment(
                customers.get(8),
                "Via Cavour 33, 30121 Venezia",
                today.minusDays(7),
                "Consegna completata con successo"
            );
            shipment9.setStatus(ShipmentStatus.DELIVERED);
            shipment9.setDeliveryDate(today.minusDays(3));
            shipment9.setTrackingActive(false);
            shipment9 = shipmentRepository.save(shipment9);
            shipmentProductRepository.save(new ShipmentProduct(shipment9, products.get(16), 2)); // Cavo HDMI
            shipmentProductRepository.save(new ShipmentProduct(shipment9, products.get(17), 1)); // Hub USB-C
        }
    }
}

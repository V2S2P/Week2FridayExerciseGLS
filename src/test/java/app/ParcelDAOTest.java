package app;

import app.DAO.ParcelDAO;
import app.ENUMS.DeliveryStatus;
import app.Populator.ParcelPopulator;
import app.config.HibernateConfig;
import app.entities.Parcel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ParcelDAOTest {

    private static final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactoryForTest();
    private static final ParcelDAO parcelDAO = new ParcelDAO(emf);
    private static Parcel p1;
    private static Parcel p2;

    @BeforeEach
    void setUp() {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Parcel").executeUpdate();
            em.createNativeQuery("ALTER SEQUENCE parcel_id_seq RESTART WITH 1").executeUpdate();
            em.getTransaction().commit();

            Parcel[] parcels = ParcelPopulator.populate(parcelDAO);
            p1 = parcels[0];
            p2 = parcels[1];
        } catch (Exception e){
            e.printStackTrace();
        }
    }


    @AfterAll
    void tearDown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("EntityManagerFactory closed.");
        }
    }

    @Test
    void getInstance() {
        assertNotNull(emf);
    }

    @Test
    void createParcel() {
        Parcel p3 = Parcel.builder()
                .trackingNumber("TRACK789")
                .senderName("Cersei Lannister")
                .receiverName("Arya Stark")
                .deliveryStatus(DeliveryStatus.PENDING)
                .updated(LocalDateTime.now())
                .build();
        p3 = parcelDAO.CreateParcel(p3);
        assertNotNull(p3.getId());

        List<Parcel> parcels = parcelDAO.getAllParcels();
        assertEquals(3, parcels.size());
    }

    @Test
    void getParcelByTrackingNumber() {
        Parcel found = parcelDAO.getParcelByTrackingNumber(p1.getTrackingNumber());
        assertNotNull(found);
        assertEquals(p1.getTrackingNumber(), found.getTrackingNumber());
        assertEquals(p1.getSenderName(), found.getSenderName());
    }

    @Test
    void updateParcelStatus() {
        p1.setDeliveryStatus(DeliveryStatus.DELIVERED);
        boolean updated = parcelDAO.updateParcelStatus(p1);
        assertTrue(updated);

        Parcel found = parcelDAO.getParcelByTrackingNumber(p1.getTrackingNumber());
        assertEquals(DeliveryStatus.DELIVERED, found.getDeliveryStatus());
    }

    @Test
    void deleteParcel() {
        boolean deleted = parcelDAO.deleteParcel(p1);
        assertTrue(deleted);

        List<Parcel> parcels = parcelDAO.getAllParcels();
        assertEquals(1, parcels.size());
        assertEquals(p2.getTrackingNumber(), parcels.get(0).getTrackingNumber());
    }

    @Test
    void getAllParcels() {
        List<Parcel> parcels = parcelDAO.getAllParcels();
        assertEquals(2, parcels.size());
    }
}

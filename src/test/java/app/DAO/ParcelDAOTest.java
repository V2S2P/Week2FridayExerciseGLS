package app.DAO;

import app.config.HibernateConfig;
import app.entities.Parcel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParcelDAOTest {
    private static final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactoryForTest();
    private static final ParcelDAO parcelDAO = ParcelDAO.getInstance(emf);
    private static Parcel p1;
    private static Parcel p2;

    @BeforeEach
    void setUp() {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Parcel ").executeUpdate();
            em.createNativeQuery("ALTER SEQUENCE parcel_id_seq RESTART WITH 1");
            em.getTransaction().commit();
            Parcel[] parcels = StudentPopulator.populate(studentDAO);
            p1 = parcels[0];
            p2 = parcels[1];
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void createParcel() {
    }

    @Test
    void getParcelByTrackingNumber() {
    }

    @Test
    void getAllParcels() {
    }

    @Test
    void updateParcelStatus() {
    }

    @Test
    void deleteParcel() {
    }
}
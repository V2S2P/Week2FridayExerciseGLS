package app.DAO;

import app.entities.Parcel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class ParcelDAO {
    private EntityManagerFactory emf;

    public ParcelDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Parcel CreateParcel(Parcel parcel) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            parcel = em.merge(parcel);
            em.getTransaction().commit();
            return parcel;
        } catch (Exception e) {
            System.out.println("Error during creation of parcel: " + e.getMessage());
            return null;
        }
    }

    public Parcel getParcelByTrackingNumber(String trackingNumber) {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Parcel> query = em.createQuery(
                    "select p from Parcel p where p.trackingNumber = :trackingNumber", Parcel.class);
            query.setParameter("trackingNumber", trackingNumber);

            return query.getSingleResult();
        }
    }

    public List<Parcel> getAllParcels() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Parcel> query = em.createQuery("select p from Parcel p", Parcel.class);
            return query.getResultList();
        }
    }

    public boolean updateParcelStatus(Parcel parcel) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.merge(parcel);
            em.getTransaction().commit();
            return true;
        }
    }

    //Perhaps better to delete on trackingNumber instead of Parcel object
    public boolean deleteParcel(Parcel parcel) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            if (parcel.getReceiverName() != null) {
                em.remove(parcel);
                em.getTransaction().commit();
                return true;
            } else {
                System.out.println("Parcel has no receiver name");
                return false;
            }
        }
    }
    public boolean deleteParcelByTrackingNumber(String trackingNumber) {
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            if (trackingNumber != null) {
                em.remove(em.find(Parcel.class, trackingNumber));
                em.getTransaction().commit();
                return true;
            }else  {
                System.out.println("Tracking number is null");
                return false;
            }
        }
    }
}

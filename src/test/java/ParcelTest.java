import app.DAO.ParcelDAO;
import app.config.HibernateConfig;
import app.entities.Parcel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import lombok.Builder;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Builder

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ParcelTest {

        private static final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactoryForTest();
        private static final ParcelDAO parcelDAO = parcelDAO.getInstance(emf);
        private static Student s1;
        private static Student s2;

        @BeforeEach
        void setUp() {
            try (EntityManager em = emf.createEntityManager()) {
                em.getTransaction().begin();
                em.createQuery("DELETE FROM Parcel").executeUpdate();
                em.createNativeQuery("ALTER SEQUENCE parcel_id_seq RESTART WITH 1");
                em.getTransaction().commit();
                Parcel[] students = StudentPopulator.populate(parcelDAO);
                s1 = students[0];
                s2 = students[1];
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
            Parcel s3 = Parcel.builder()
                    .name("Cercei Lanister")
                    .age(35)
                    .phone("656-456-7690")
                    .courseId(1L)
                    .email("cercei@kingslanding.com")
                    .status(StudentStatus.ACTIVE)
                    .enrollmentDate(LocalDate.of(2023, 3, 11))
                    .dateOfBirth(LocalDate.of(1990, 5, 15))
                    .build();
            s3 = ParcelDAO.createStudent(s3);
            assertNotNull(s3.getId());
            List<Student> students = studentDAO.getAllStudents();
            assertEquals(3, students.size());
        }

        @Test
        void updateStudent() {
            Student s1ToUpdate = Student.builder()
                    .id(s1.getId())
                    .name("Arya Stark")
                    .age(22)
                    .phone("123-456-7890")
                    .courseId(1L)
                    .email("arya@winterfell.com")
                    .status(StudentStatus.ACTIVE)
                    .enrollmentDate(LocalDate.of(2023, 10, 1))
                    .dateOfBirth(LocalDate.of(2010, 7, 17))
                    .createdAt(s1.getCreatedAt())
                    .build();
            s1ToUpdate = studentDAO.updateStudent(s1ToUpdate);
            s1 = studentDAO.getStudentById(s1ToUpdate.getId());
            assertThat(s1ToUpdate, samePropertyValuesAs(s1));
        }

        @Test
        void updateStudentName() {
            s1 = studentDAO.updateStudentName(s1.getId(), "Arya Stark");
            Student s3 = studentDAO.getStudentById(s1.getId());
            assertEquals("Arya Stark", s3.getName());
        }

        @Test
        void removeStudent() {
            studentDAO.removeStudent(s1.getId());
            List<Student> students = studentDAO.getAllStudents();
            assertEquals(1, students.size());
            assertEquals(s2.getId(), students.get(0).getId());
        }

        @Test
        void getAllStudents() {
            List<Student> students = studentDAO.getAllStudents();
            assertEquals(2, students.size());
        }
    }
}

package app.entities;
import app.ENUMS.DeliveryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@AllArgsConstructor
@Builder
@ToString

@Entity
public class Parcel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private long id;

    @Column(unique = true, nullable = false)
    private String trackingNumber;

    @Column(nullable = false)
    private String senderName;

    @Column(nullable = false)
    private String receiverName;

    @Column(nullable = false)
    private DeliveryStatus deliveryStatus;

    @Column(nullable = false)
    private LocalDateTime updated;

    public Parcel() {
    }

    //When we use merge() on an existing "parcel" object, the "updated" variable/column(in the database) will be updated automatically.
    @PreUpdate
    public void onUpdate(){
        this.updated = LocalDateTime.now();
    }
    //When we use merge() or persist() for a new "parcel" object, the "updated" variable/column(in the database) will be updated automatically.
    @PrePersist
    public void onPersist(){
        this.updated = LocalDateTime.now();
    }
}

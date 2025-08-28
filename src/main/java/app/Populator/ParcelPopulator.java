package app.Populator;

import app.DAO.ParcelDAO;
import app.ENUMS.DeliveryStatus;
import app.entities.Parcel;

import java.time.LocalDateTime;

public class ParcelPopulator {

    public static Parcel[] populate(ParcelDAO parcelDAO) {
        Parcel p1 = Parcel.builder()
                .trackingNumber("TRACK123")
                .senderName("Ned Stark")
                .receiverName("Robert Baratheon")
                .deliveryStatus(DeliveryStatus.PENDING)
                .updated(LocalDateTime.now())
                .build();
        p1 = parcelDAO.CreateParcel(p1);

        Parcel p2 = Parcel.builder()
                .trackingNumber("TRACK456")
                .senderName("Daenerys Targaryen")
                .receiverName("Jon Snow")
                .deliveryStatus(DeliveryStatus.PENDING)
                .updated(LocalDateTime.now())
                .build();
        p2 = parcelDAO.CreateParcel(p2);

        return new Parcel[]{p1, p2};
    }
}

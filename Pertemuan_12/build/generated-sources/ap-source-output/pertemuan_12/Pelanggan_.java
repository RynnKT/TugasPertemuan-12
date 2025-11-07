package pertemuan_12;

import javax.annotation.processing.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import pertemuan_12.Booking;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-11-07T08:14:57", comments="EclipseLink-2.7.12.v20230209-rNA")
@StaticMetamodel(Pelanggan.class)
public class Pelanggan_ { 

    public static volatile SingularAttribute<Pelanggan, String> nama;
    public static volatile SingularAttribute<Pelanggan, Integer> idPelanggan;
    public static volatile SingularAttribute<Pelanggan, String> noHp;
    public static volatile CollectionAttribute<Pelanggan, Booking> bookingCollection;
    public static volatile SingularAttribute<Pelanggan, String> email;

}
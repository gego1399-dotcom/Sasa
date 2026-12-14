package sc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import dc.c1;
import dc.i1;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class o extends c1 implements n {
    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 2) {
            ((d) this).k(parcel.readString(), parcel.readString(), (Bundle) i1.a(parcel, Bundle.CREATOR), parcel.readLong());
            parcel2.writeNoException();
            return true;
        }
        if (i10 == 11) {
            Map L10 = ((d) this).L();
            parcel2.writeNoException();
            parcel2.writeMap(L10);
            return true;
        }
        l lVar = null;
        j jVar = null;
        if (i10 == 21) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementInterceptor");
                lVar = queryLocalInterface instanceof l ? (l) queryLocalInterface : new m(readStrongBinder, "com.google.android.gms.tagmanager.IMeasurementInterceptor", 3);
            }
            ((d) this).Z(lVar);
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 22) {
            return false;
        }
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementEventListener");
            jVar = queryLocalInterface2 instanceof j ? (j) queryLocalInterface2 : new k(readStrongBinder2, "com.google.android.gms.tagmanager.IMeasurementEventListener", 3);
        }
        ((d) this).B0(jVar);
        parcel2.writeNoException();
        return true;
    }
}

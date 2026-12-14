package kc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;
import ec.r;
import ec.s;
import ec.t;
import ec.u;

/* loaded from: classes3.dex */
public final class f extends Yb.a {
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator", 3);
    }

    public final C4032a K0() {
        C4032a c4032a;
        Parcel G02 = G0(4, H0());
        IBinder readStrongBinder = G02.readStrongBinder();
        if (readStrongBinder == null) {
            c4032a = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            c4032a = queryLocalInterface instanceof C4032a ? (C4032a) queryLocalInterface : new C4032a(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 3);
        }
        G02.recycle();
        return c4032a;
    }

    public final h L0(Ub.c cVar, GoogleMapOptions googleMapOptions) {
        h hVar;
        Parcel H02 = H0();
        r.d(H02, cVar);
        r.c(H02, googleMapOptions);
        Parcel G02 = G0(3, H02);
        IBinder readStrongBinder = G02.readStrongBinder();
        if (readStrongBinder == null) {
            hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            hVar = queryLocalInterface instanceof h ? (h) queryLocalInterface : new h(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 3);
        }
        G02.recycle();
        return hVar;
    }

    public final u M0() {
        u sVar;
        Parcel G02 = G0(5, H0());
        IBinder readStrongBinder = G02.readStrongBinder();
        int i10 = t.f44018b;
        if (readStrongBinder == null) {
            sVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            sVar = queryLocalInterface instanceof u ? (u) queryLocalInterface : new s(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 3);
        }
        G02.recycle();
        return sVar;
    }

    public final void N0(Ub.c cVar, String str) {
        Parcel H02 = H0();
        r.d(H02, cVar);
        H02.writeString(str);
        J0(12, H02);
    }

    public final void O0(Ub.c cVar) {
        Parcel H02 = H0();
        r.d(H02, cVar);
        H02.writeInt(20000000);
        J0(6, H02);
    }

    public final void P0(Ub.c cVar) {
        Parcel H02 = H0();
        r.d(H02, cVar);
        J0(11, H02);
    }

    public final int f() {
        Parcel G02 = G0(9, H0());
        int readInt = G02.readInt();
        G02.recycle();
        return readInt;
    }
}

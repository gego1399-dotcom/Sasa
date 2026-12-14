package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import ec.InterfaceC3192A;
import ec.r;
import ec.y;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3192A f51367a;

    public d(InterfaceC3192A interfaceC3192A) {
        this.f51367a = (InterfaceC3192A) Preconditions.checkNotNull(interfaceC3192A);
    }

    public final LatLngBounds a() {
        try {
            y yVar = (y) this.f51367a;
            Parcel G02 = yVar.G0(10, yVar.H0());
            LatLngBounds latLngBounds = (LatLngBounds) r.a(G02, LatLngBounds.CREATOR);
            G02.recycle();
            return latLngBounds;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final String b() {
        try {
            y yVar = (y) this.f51367a;
            Parcel G02 = yVar.G0(2, yVar.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final LatLng c() {
        try {
            y yVar = (y) this.f51367a;
            Parcel G02 = yVar.G0(4, yVar.H0());
            LatLng latLng = (LatLng) r.a(G02, LatLng.CREATOR);
            G02.recycle();
            return latLng;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        try {
            InterfaceC3192A interfaceC3192A = this.f51367a;
            InterfaceC3192A interfaceC3192A2 = ((d) obj).f51367a;
            y yVar = (y) interfaceC3192A;
            Parcel H02 = yVar.H0();
            r.d(H02, interfaceC3192A2);
            Parcel G02 = yVar.G0(19, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            y yVar = (y) this.f51367a;
            Parcel G02 = yVar.G0(20, yVar.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}

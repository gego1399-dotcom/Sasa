package com.google.android.gms.internal.identity;

import V3.C0984n;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.o;
import com.google.android.gms.location.p;
import com.google.android.gms.location.q;
import za.f;

/* loaded from: classes3.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new C0984n(26);

    /* renamed from: a, reason: collision with root package name */
    public final int f29571a;

    /* renamed from: b, reason: collision with root package name */
    public final zzh f29572b;

    /* renamed from: c, reason: collision with root package name */
    public final q f29573c;

    /* renamed from: d, reason: collision with root package name */
    public final S f29574d;

    public zzj(int i10, zzh zzhVar, IBinder iBinder, IBinder iBinder2) {
        q oVar;
        this.f29571a = i10;
        this.f29572b = zzhVar;
        S s6 = null;
        if (iBinder == null) {
            oVar = null;
        } else {
            int i11 = p.f30651b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            oVar = queryLocalInterface instanceof q ? (q) queryLocalInterface : new o(iBinder, "com.google.android.gms.location.IDeviceOrientationListener", 1);
        }
        this.f29573c = oVar;
        if (iBinder2 != null) {
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            s6 = queryLocalInterface2 instanceof S ? (S) queryLocalInterface2 : new Q(iBinder2);
        }
        this.f29574d = s6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29571a);
        f.O0(parcel, 2, this.f29572b, i10);
        q qVar = this.f29573c;
        f.J0(parcel, 3, qVar == null ? null : qVar.asBinder());
        S s6 = this.f29574d;
        f.J0(parcel, 4, s6 != null ? s6.asBinder() : null);
        f.W0(V0, parcel);
    }
}

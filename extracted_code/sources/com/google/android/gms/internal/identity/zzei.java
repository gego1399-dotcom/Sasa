package com.google.android.gms.internal.identity;

import V3.C0984n;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.r;
import com.google.android.gms.location.s;
import com.google.android.gms.location.t;
import com.google.android.gms.location.u;
import com.google.android.gms.location.v;
import com.google.android.gms.location.w;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzei> CREATOR = new C0984n(21);

    /* renamed from: a, reason: collision with root package name */
    public final int f29547a;

    /* renamed from: b, reason: collision with root package name */
    public final zzeg f29548b;

    /* renamed from: c, reason: collision with root package name */
    public final w f29549c;

    /* renamed from: d, reason: collision with root package name */
    public final t f29550d;

    /* renamed from: e, reason: collision with root package name */
    public final PendingIntent f29551e;

    /* renamed from: f, reason: collision with root package name */
    public final S f29552f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29553g;

    public zzei(int i10, zzeg zzegVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        w wVar;
        t tVar;
        this.f29547a = i10;
        this.f29548b = zzegVar;
        S s6 = null;
        if (iBinder != null) {
            int i11 = v.f30653b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            wVar = queryLocalInterface instanceof w ? (w) queryLocalInterface : new u(iBinder, "com.google.android.gms.location.ILocationListener", 1);
        } else {
            wVar = null;
        }
        this.f29549c = wVar;
        this.f29551e = pendingIntent;
        if (iBinder2 != null) {
            int i12 = s.f30652b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            tVar = queryLocalInterface2 instanceof t ? (t) queryLocalInterface2 : new r(iBinder2, "com.google.android.gms.location.ILocationCallback", 1);
        } else {
            tVar = null;
        }
        this.f29550d = tVar;
        if (iBinder3 != null) {
            IInterface queryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            s6 = queryLocalInterface3 instanceof S ? (S) queryLocalInterface3 : new Q(iBinder3);
        }
        this.f29552f = s6;
        this.f29553g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29547a);
        f.O0(parcel, 2, this.f29548b, i10);
        w wVar = this.f29549c;
        f.J0(parcel, 3, wVar == null ? null : wVar.asBinder());
        f.O0(parcel, 4, this.f29551e, i10);
        t tVar = this.f29550d;
        f.J0(parcel, 5, tVar == null ? null : tVar.asBinder());
        S s6 = this.f29552f;
        f.J0(parcel, 6, s6 != null ? s6.asBinder() : null);
        f.P0(parcel, 8, this.f29553g, false);
        f.W0(V0, parcel);
    }
}

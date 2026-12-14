package com.google.android.gms.common.internal;

import Ib.InterfaceC0512a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;

/* loaded from: classes3.dex */
public final class zaaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaaa> CREATOR = new m(10);

    /* renamed from: a, reason: collision with root package name */
    public final int f29099a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f29100b;

    /* renamed from: c, reason: collision with root package name */
    public final ConnectionResult f29101c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29102d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29103e;

    public zaaa(int i10, IBinder iBinder, ConnectionResult connectionResult, boolean z5, boolean z6) {
        this.f29099a = i10;
        this.f29100b = iBinder;
        this.f29101c = connectionResult;
        this.f29102d = z5;
        this.f29103e = z6;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zaaa)) {
            return false;
        }
        zaaa zaaaVar = (zaaa) obj;
        return this.f29101c.equals(zaaaVar.f29101c) && Objects.equal(f(), zaaaVar.f());
    }

    public final InterfaceC0512a f() {
        IBinder iBinder = this.f29100b;
        if (iBinder == null) {
            return null;
        }
        return AccountAccessor.G0(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29099a);
        za.f.J0(parcel, 2, this.f29100b);
        za.f.O0(parcel, 3, this.f29101c, i10);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f29102d ? 1 : 0);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f29103e ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}

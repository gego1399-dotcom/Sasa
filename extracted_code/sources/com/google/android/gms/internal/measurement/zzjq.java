package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class zzjq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjq> CREATOR = new C2140c5(5);

    /* renamed from: a, reason: collision with root package name */
    public final String f30574a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30575b;

    /* renamed from: c, reason: collision with root package name */
    public final zzjo f30576c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30577d;

    public zzjq(String str, String str2, zzjo zzjoVar, boolean z5) {
        this.f30574a = str;
        this.f30575b = str2;
        this.f30576c = zzjoVar;
        this.f30577d = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzjq)) {
            return false;
        }
        zzjq zzjqVar = (zzjq) obj;
        return Ol.d.Q(this.f30574a, zzjqVar.f30574a) && Ol.d.Q(this.f30575b, zzjqVar.f30575b) && Ol.d.Q(this.f30576c, zzjqVar.f30576c) && this.f30577d == zzjqVar.f30577d;
    }

    public final void f(StringBuilder sb2) {
        sb2.append("FlagOverride(");
        sb2.append(this.f30574a);
        sb2.append(", ");
        sb2.append(this.f30575b);
        sb2.append(", ");
        this.f30576c.f(sb2);
        sb2.append(", ");
        sb2.append(this.f30577d);
        sb2.append(")");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        f(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 2, this.f30574a, false);
        za.f.P0(parcel, 3, this.f30575b, false);
        za.f.O0(parcel, 4, this.f30576c, i10);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30577d ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}

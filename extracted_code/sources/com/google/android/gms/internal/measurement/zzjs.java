package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjs> CREATOR = new C2140c5(6);

    /* renamed from: a, reason: collision with root package name */
    public final List f30578a;

    public zzjs(ArrayList arrayList) {
        this.f30578a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzjs) {
            return this.f30578a.equals(((zzjs) obj).f30578a);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlagOverrides(");
        boolean z5 = true;
        for (zzjq zzjqVar : this.f30578a) {
            if (!z5) {
                sb2.append(", ");
            }
            zzjqVar.f(sb2);
            z5 = false;
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.T0(parcel, 2, this.f30578a);
        za.f.W0(V0, parcel);
    }
}

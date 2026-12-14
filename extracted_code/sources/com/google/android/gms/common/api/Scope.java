package com.google.android.gms.common.api;

import Fb.p;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new p(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f28741a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28742b;

    public Scope(int i10, String str) {
        Preconditions.checkNotEmpty(str, "scopeUri must not be null or empty");
        this.f28741a = i10;
        this.f28742b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f28742b.equals(((Scope) obj).f28742b);
    }

    public String getScopeUri() {
        return this.f28742b;
    }

    public final int hashCode() {
        return this.f28742b.hashCode();
    }

    public final String toString() {
        return this.f28742b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28741a);
        f.P0(parcel, 2, getScopeUri(), false);
        f.W0(V0, parcel);
    }
}

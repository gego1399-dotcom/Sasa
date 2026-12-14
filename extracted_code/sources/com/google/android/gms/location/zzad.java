package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;

/* loaded from: classes3.dex */
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzad> CREATOR = new k(3);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f30654a;

    /* renamed from: b, reason: collision with root package name */
    public final ClientIdentity f30655b;

    public zzad(boolean z5, ClientIdentity clientIdentity) {
        this.f30654a = z5;
        this.f30655b = clientIdentity;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzad)) {
            return false;
        }
        zzad zzadVar = (zzad) obj;
        return this.f30654a == zzadVar.f30654a && Objects.equal(this.f30655b, zzadVar.f30655b);
    }

    public final int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f30654a));
    }

    public final String toString() {
        StringBuilder m = j0.f.m("LocationAvailabilityRequest[");
        if (this.f30654a) {
            m.append("bypass, ");
        }
        ClientIdentity clientIdentity = this.f30655b;
        if (clientIdentity != null) {
            m.append("impersonation=");
            m.append(clientIdentity);
            m.append(", ");
        }
        m.setLength(m.length() - 2);
        m.append(']');
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30654a ? 1 : 0);
        za.f.O0(parcel, 2, this.f30655b, i10);
        za.f.W0(V0, parcel);
    }
}

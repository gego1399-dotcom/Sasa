package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.H;

/* loaded from: classes3.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new k(1);

    /* renamed from: a, reason: collision with root package name */
    public final long f30611a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30612b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30613c;

    /* renamed from: d, reason: collision with root package name */
    public final ClientIdentity f30614d;

    public LastLocationRequest(long j10, int i10, boolean z5, ClientIdentity clientIdentity) {
        this.f30611a = j10;
        this.f30612b = i10;
        this.f30613c = z5;
        this.f30614d = clientIdentity;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.f30611a == lastLocationRequest.f30611a && this.f30612b == lastLocationRequest.f30612b && this.f30613c == lastLocationRequest.f30613c && Objects.equal(this.f30614d, lastLocationRequest.f30614d);
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.f30611a), Integer.valueOf(this.f30612b), Boolean.valueOf(this.f30613c));
    }

    public final String toString() {
        StringBuilder m = j0.f.m("LastLocationRequest[");
        long j10 = this.f30611a;
        if (j10 != Long.MAX_VALUE) {
            m.append("maxAge=");
            H.a(j10, m);
        }
        int i10 = this.f30612b;
        if (i10 != 0) {
            m.append(", ");
            m.append(android.support.v4.media.session.a.O(i10));
        }
        if (this.f30613c) {
            m.append(", bypass");
        }
        ClientIdentity clientIdentity = this.f30614d;
        if (clientIdentity != null) {
            m.append(", impersonation=");
            m.append(clientIdentity);
        }
        m.append(']');
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 8);
        parcel.writeLong(this.f30611a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30612b);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30613c ? 1 : 0);
        za.f.O0(parcel, 5, this.f30614d, i10);
        za.f.W0(V0, parcel);
    }
}

package com.google.android.gms.location;

import A.B;
import a.AbstractC1046a;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.H;

/* loaded from: classes3.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new k(17);

    /* renamed from: a, reason: collision with root package name */
    public final long f30592a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30593b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30594c;

    /* renamed from: d, reason: collision with root package name */
    public final long f30595d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f30596e;

    /* renamed from: f, reason: collision with root package name */
    public final int f30597f;

    /* renamed from: g, reason: collision with root package name */
    public final WorkSource f30598g;

    /* renamed from: h, reason: collision with root package name */
    public final ClientIdentity f30599h;

    public CurrentLocationRequest(long j10, int i10, int i11, long j11, boolean z5, int i12, WorkSource workSource, ClientIdentity clientIdentity) {
        this.f30592a = j10;
        this.f30593b = i10;
        this.f30594c = i11;
        this.f30595d = j11;
        this.f30596e = z5;
        this.f30597f = i12;
        this.f30598g = workSource;
        this.f30599h = clientIdentity;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.f30592a == currentLocationRequest.f30592a && this.f30593b == currentLocationRequest.f30593b && this.f30594c == currentLocationRequest.f30594c && this.f30595d == currentLocationRequest.f30595d && this.f30596e == currentLocationRequest.f30596e && this.f30597f == currentLocationRequest.f30597f && Objects.equal(this.f30598g, currentLocationRequest.f30598g) && Objects.equal(this.f30599h, currentLocationRequest.f30599h);
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.f30592a), Integer.valueOf(this.f30593b), Integer.valueOf(this.f30594c), Long.valueOf(this.f30595d));
    }

    public final String toString() {
        String str;
        StringBuilder m = j0.f.m("CurrentLocationRequest[");
        m.append(AbstractC1046a.X(this.f30594c));
        long j10 = this.f30592a;
        if (j10 != Long.MAX_VALUE) {
            m.append(", maxAge=");
            H.a(j10, m);
        }
        long j11 = this.f30595d;
        if (j11 != Long.MAX_VALUE) {
            B.y(m, ", duration=", j11, "ms");
        }
        int i10 = this.f30593b;
        if (i10 != 0) {
            m.append(", ");
            m.append(android.support.v4.media.session.a.O(i10));
        }
        if (this.f30596e) {
            m.append(", bypass");
        }
        int i11 = this.f30597f;
        if (i11 != 0) {
            m.append(", ");
            if (i11 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i11 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "THROTTLE_NEVER";
            }
            m.append(str);
        }
        WorkSource workSource = this.f30598g;
        if (!WorkSourceUtil.isEmpty(workSource)) {
            m.append(", workSource=");
            m.append(workSource);
        }
        ClientIdentity clientIdentity = this.f30599h;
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
        parcel.writeLong(this.f30592a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30593b);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30594c);
        za.f.U0(parcel, 4, 8);
        parcel.writeLong(this.f30595d);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30596e ? 1 : 0);
        za.f.O0(parcel, 6, this.f30598g, i10);
        za.f.U0(parcel, 7, 4);
        parcel.writeInt(this.f30597f);
        za.f.O0(parcel, 9, this.f30599h, i10);
        za.f.W0(V0, parcel);
    }
}

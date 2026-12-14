package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ProxyRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new m(3);

    /* renamed from: a, reason: collision with root package name */
    public final String f28589a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28590b;

    /* renamed from: c, reason: collision with root package name */
    public final long f28591c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f28592d;

    /* renamed from: e, reason: collision with root package name */
    public final int f28593e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f28594f;

    public ProxyRequest(int i10, String str, int i11, long j10, byte[] bArr, Bundle bundle) {
        this.f28593e = i10;
        this.f28589a = str;
        this.f28590b = i11;
        this.f28591c = j10;
        this.f28592d = bArr;
        this.f28594f = bundle;
    }

    public final String toString() {
        return "ProxyRequest[ url: " + this.f28589a + ", method: " + this.f28590b + " ]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f28589a, false);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f28590b);
        f.U0(parcel, 3, 8);
        parcel.writeLong(this.f28591c);
        f.G0(parcel, 4, this.f28592d, false);
        f.F0(parcel, 5, this.f28594f, false);
        f.U0(parcel, 1000, 4);
        parcel.writeInt(this.f28593e);
        f.W0(V0, parcel);
    }
}

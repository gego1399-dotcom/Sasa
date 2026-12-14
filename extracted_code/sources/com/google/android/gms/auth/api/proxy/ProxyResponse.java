package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ProxyResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new m(4);

    /* renamed from: a, reason: collision with root package name */
    public final int f28595a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f28596b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28597c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f28598d;

    /* renamed from: e, reason: collision with root package name */
    public final int f28599e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f28600f;

    public ProxyResponse(int i10, int i11, PendingIntent pendingIntent, int i12, Bundle bundle, byte[] bArr) {
        this.f28599e = i10;
        this.f28595a = i11;
        this.f28597c = i12;
        this.f28600f = bundle;
        this.f28598d = bArr;
        this.f28596b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28595a);
        f.O0(parcel, 2, this.f28596b, i10);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f28597c);
        f.F0(parcel, 4, this.f28600f, false);
        f.G0(parcel, 5, this.f28598d, false);
        f.U0(parcel, 1000, 4);
        parcel.writeInt(this.f28599e);
        f.W0(V0, parcel);
    }
}

package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public final class WalletObjectMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WalletObjectMessage> CREATOR = new C5196a(8);

    /* renamed from: a, reason: collision with root package name */
    public String f31070a;

    /* renamed from: b, reason: collision with root package name */
    public String f31071b;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterval f31072c;

    /* renamed from: d, reason: collision with root package name */
    public UriData f31073d;

    /* renamed from: e, reason: collision with root package name */
    public UriData f31074e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31070a, false);
        f.P0(parcel, 3, this.f31071b, false);
        f.O0(parcel, 4, this.f31072c, i10);
        f.O0(parcel, 5, this.f31073d, i10);
        f.O0(parcel, 6, this.f31074e, i10);
        f.W0(V0, parcel);
    }
}

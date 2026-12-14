package com.google.android.gms.internal.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C3546a(7);

    /* renamed from: a, reason: collision with root package name */
    public String[] f30585a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f30586b;

    /* renamed from: c, reason: collision with root package name */
    public RemoteViews f30587c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f30588d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.Q0(parcel, 1, this.f30585a, false);
        f.K0(parcel, 2, this.f30586b, false);
        f.O0(parcel, 3, this.f30587c, i10);
        f.G0(parcel, 4, this.f30588d, false);
        f.W0(V0, parcel);
    }
}

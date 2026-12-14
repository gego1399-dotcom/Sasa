package com.google.android.gms.internal.wallet;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new C3546a(6);

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f30584a;

    public zzk(PendingIntent pendingIntent) {
        this.f30584a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 1, this.f30584a, i10);
        f.W0(V0, parcel);
    }
}

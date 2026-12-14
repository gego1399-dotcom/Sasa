package com.google.android.gms.internal.identity;

import V3.C0984n;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import za.f;

/* loaded from: classes3.dex */
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = new C0984n(23);

    /* renamed from: a, reason: collision with root package name */
    public final L f29563a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f29564b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29565c;

    public zzem(List list, PendingIntent pendingIntent, String str) {
        L x10;
        if (list == null) {
            J j10 = L.f29505b;
            x10 = M.f29506e;
        } else {
            x10 = L.x(list);
        }
        this.f29563a = x10;
        this.f29564b = pendingIntent;
        this.f29565c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.R0(parcel, 1, this.f29563a);
        f.O0(parcel, 2, this.f29564b, i10);
        f.P0(parcel, 3, this.f29565c, false);
        f.W0(V0, parcel);
    }
}

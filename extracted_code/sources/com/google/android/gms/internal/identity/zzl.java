package com.google.android.gms.internal.identity;

import Fb.k;
import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class zzl extends AbstractSafeParcelable implements k {
    public static final Parcelable.Creator<zzl> CREATOR;

    /* renamed from: a, reason: collision with root package name */
    public final Status f29575a;

    static {
        new zzl(Status.RESULT_SUCCESS);
        CREATOR = new C0984n(27);
    }

    public zzl(Status status) {
        this.f29575a = status;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f29575a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 1, this.f29575a, i10);
        f.W0(V0, parcel);
    }
}

package com.google.android.gms.signin.internal;

import Fb.k;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zag extends AbstractSafeParcelable implements k {
    public static final Parcelable.Creator<zag> CREATOR = new x1(7);

    /* renamed from: a, reason: collision with root package name */
    public final List f30904a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30905b;

    public zag(String str, ArrayList arrayList) {
        this.f30904a = arrayList;
        this.f30905b = str;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f30905b != null ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.R0(parcel, 1, this.f30904a);
        f.P0(parcel, 2, this.f30905b, false);
        f.W0(V0, parcel);
    }
}

package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public final class LabelValueRow extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LabelValueRow> CREATOR = new C5196a(2);

    /* renamed from: a, reason: collision with root package name */
    public final String f31052a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31053b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f31054c;

    public LabelValueRow(String str, String str2, ArrayList arrayList) {
        this.f31052a = str;
        this.f31053b = str2;
        this.f31054c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31052a, false);
        f.P0(parcel, 3, this.f31053b, false);
        f.T0(parcel, 4, this.f31054c);
        f.W0(V0, parcel);
    }
}

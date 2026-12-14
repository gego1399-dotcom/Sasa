package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class StyleSpan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StyleSpan> CREATOR = new C3546a(11);

    /* renamed from: a, reason: collision with root package name */
    public final StrokeStyle f30782a;

    /* renamed from: b, reason: collision with root package name */
    public final double f30783b;

    public StyleSpan(StrokeStyle strokeStyle, double d7) {
        if (d7 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.f30782a = strokeStyle;
        this.f30783b = d7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30782a, i10);
        f.U0(parcel, 3, 8);
        parcel.writeDouble(this.f30783b);
        f.W0(V0, parcel);
    }
}

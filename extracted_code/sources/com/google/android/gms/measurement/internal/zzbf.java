package com.google.android.gms.measurement.internal;

import Ak.M;
import Fb.r;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Iterator;
import za.f;

/* loaded from: classes.dex */
public final class zzbf extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbf> CREATOR = new r(8);

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f30820a;

    public zzbf(Bundle bundle) {
        this.f30820a = bundle;
    }

    public final Double R() {
        return Double.valueOf(this.f30820a.getDouble(AppMeasurementSdk.ConditionalUserProperty.VALUE));
    }

    public final String c0() {
        return this.f30820a.getString("currency");
    }

    public final Object f(String str) {
        return this.f30820a.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new M(this);
    }

    public final String toString() {
        return this.f30820a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.F0(parcel, 2, x0(), false);
        f.W0(V0, parcel);
    }

    public final Bundle x0() {
        return new Bundle(this.f30820a);
    }
}

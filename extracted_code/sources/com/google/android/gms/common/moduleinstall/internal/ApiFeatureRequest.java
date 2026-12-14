package com.google.android.gms.common.moduleinstall.internal;

import Lb.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new m(20);

    /* renamed from: a, reason: collision with root package name */
    public final List f29140a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29141b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29142c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29143d;

    public ApiFeatureRequest(ArrayList arrayList, boolean z5, String str, String str2) {
        Preconditions.checkNotNull(arrayList);
        this.f29140a = arrayList;
        this.f29141b = z5;
        this.f29142c = str;
        this.f29143d = str2;
    }

    public static ApiFeatureRequest fromModuleInstallRequest(a aVar) {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f29141b == apiFeatureRequest.f29141b && Objects.equal(this.f29140a, apiFeatureRequest.f29140a) && Objects.equal(this.f29142c, apiFeatureRequest.f29142c) && Objects.equal(this.f29143d, apiFeatureRequest.f29143d);
    }

    public List<Feature> getApiFeatures() {
        return this.f29140a;
    }

    public final int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f29141b), this.f29140a, this.f29142c, this.f29143d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.T0(parcel, 1, getApiFeatures());
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29141b ? 1 : 0);
        f.P0(parcel, 3, this.f29142c, false);
        f.P0(parcel, 4, this.f29143d, false);
        f.W0(V0, parcel);
    }
}

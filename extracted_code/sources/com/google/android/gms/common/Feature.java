package com.google.android.gms.common;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new r(7);

    /* renamed from: a, reason: collision with root package name */
    public final String f28689a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28690b;

    /* renamed from: c, reason: collision with root package name */
    public final long f28691c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28692d;

    public Feature(String str, int i10, long j10, boolean z5) {
        this.f28689a = str;
        this.f28690b = i10;
        this.f28691c = j10;
        this.f28692d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (matches(feature) && getIsFullyRolledOut() == feature.getIsFullyRolledOut()) {
                return true;
            }
        }
        return false;
    }

    public boolean getIsFullyRolledOut() {
        return this.f28692d;
    }

    public String getName() {
        return this.f28689a;
    }

    public long getVersion() {
        long j10 = this.f28691c;
        return j10 == -1 ? this.f28690b : j10;
    }

    public final int hashCode() {
        return Objects.hashCode(getName(), Long.valueOf(getVersion()), Boolean.valueOf(getIsFullyRolledOut()));
    }

    public boolean matches(Feature feature) {
        return feature != null && Objects.equal(getName(), feature.getName()) && getVersion() == feature.getVersion();
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("name", getName());
        stringHelper.add("version", Long.valueOf(getVersion()));
        stringHelper.add("is_fully_rolled_out", Boolean.valueOf(getIsFullyRolledOut()));
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 1, getName(), false);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f28690b);
        long version = getVersion();
        za.f.U0(parcel, 3, 8);
        parcel.writeLong(version);
        boolean isFullyRolledOut = getIsFullyRolledOut();
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(isFullyRolledOut ? 1 : 0);
        za.f.W0(V0, parcel);
    }

    public Feature(String str, int i10, long j10) {
        this(str, i10, j10, false);
    }

    public Feature(String str, long j10) {
        this(str, -1, j10, false);
    }

    public Feature(String str, long j10, boolean z5) {
        this(str, -1, j10, z5);
    }
}

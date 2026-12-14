package com.google.android.gms.common.api;

import A.B;
import Fb.p;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;

    /* renamed from: a, reason: collision with root package name */
    public final int f28713a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28714b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28715c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28716d;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public int f28717a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f28718b = -1;

        /* renamed from: c, reason: collision with root package name */
        public int f28719c = 0;

        /* renamed from: d, reason: collision with root package name */
        public boolean f28720d = true;

        public ComplianceOptions build() {
            return new ComplianceOptions(this.f28717a, this.f28718b, this.f28719c, this.f28720d);
        }

        public Builder setCallerProductId(int i10) {
            this.f28717a = i10;
            return this;
        }

        public Builder setDataOwnerProductId(int i10) {
            this.f28718b = i10;
            return this;
        }

        public Builder setIsUserData(boolean z5) {
            this.f28720d = z5;
            return this;
        }

        public Builder setProcessingReason(int i10) {
            this.f28719c = i10;
            return this;
        }
    }

    static {
        Builder newBuilder = newBuilder();
        newBuilder.setCallerProductId(-1);
        newBuilder.setDataOwnerProductId(-1);
        newBuilder.setProcessingReason(0);
        newBuilder.setIsUserData(true);
        newBuilder.build();
        CREATOR = new p(1);
    }

    public ComplianceOptions(int i10, int i11, int i12, boolean z5) {
        this.f28713a = i10;
        this.f28714b = i11;
        this.f28715c = i12;
        this.f28716d = z5;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.f28713a == complianceOptions.f28713a && this.f28714b == complianceOptions.f28714b && this.f28715c == complianceOptions.f28715c && this.f28716d == complianceOptions.f28716d;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f28713a), Integer.valueOf(this.f28714b), Integer.valueOf(this.f28715c), Boolean.valueOf(this.f28716d));
    }

    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.setCallerProductId(this.f28713a);
        builder.setDataOwnerProductId(this.f28714b);
        builder.setProcessingReason(this.f28715c);
        builder.setIsUserData(this.f28716d);
        return builder;
    }

    public final String toString() {
        int i10 = this.f28713a;
        int length = String.valueOf(i10).length();
        int i11 = this.f28714b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f28715c;
        int length3 = String.valueOf(i12).length();
        boolean z5 = this.f28716d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z5).length() + 1);
        B.x(sb2, "ComplianceOptions{callerProductId=", i10, ", dataOwnerProductId=", i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z5);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28713a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f28714b);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f28715c);
        f.U0(parcel, 4, 4);
        parcel.writeInt(this.f28716d ? 1 : 0);
        f.W0(V0, parcel);
    }

    public static final Builder newBuilder(Context context) {
        return newBuilder();
    }
}

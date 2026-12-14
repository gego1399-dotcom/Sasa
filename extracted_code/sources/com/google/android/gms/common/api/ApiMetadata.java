package com.google.android.gms.common.api;

import Fb.p;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = p.f5109b;

    /* renamed from: d, reason: collision with root package name */
    public static final ApiMetadata f28704d = newBuilder().build();

    /* renamed from: a, reason: collision with root package name */
    public final ComplianceOptions f28705a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f28706b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f28707c;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public ComplianceOptions f28708a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f28709b = false;

        /* renamed from: c, reason: collision with root package name */
        public boolean f28710c;

        public ApiMetadata build() {
            ApiMetadata apiMetadata = new ApiMetadata(this.f28708a, this.f28709b);
            apiMetadata.f28707c = this.f28710c;
            return apiMetadata;
        }

        public Builder setCallbackSupportEnabled(boolean z5) {
            this.f28709b = z5;
            return this;
        }

        public Builder setComplianceOptions(ComplianceOptions complianceOptions) {
            this.f28708a = complianceOptions;
            return this;
        }
    }

    static {
        Builder newBuilder = newBuilder();
        newBuilder.f28710c = true;
        newBuilder.build();
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z5) {
        this.f28705a = complianceOptions;
        this.f28706b = z5;
    }

    public static final ApiMetadata fromComplianceOptions(ComplianceOptions complianceOptions) {
        Builder newBuilder = newBuilder();
        newBuilder.setComplianceOptions(complianceOptions);
        return newBuilder.build();
    }

    public static final ApiMetadata getEmptyInstance() {
        return f28704d;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return Objects.equal(this.f28705a, apiMetadata.f28705a) && this.f28707c == apiMetadata.f28707c && this.f28706b == apiMetadata.f28706b;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28705a, Boolean.valueOf(this.f28707c), Boolean.valueOf(this.f28706b));
    }

    public Builder toBuilder() {
        Builder newBuilder = newBuilder();
        newBuilder.setComplianceOptions(this.f28705a);
        newBuilder.setCallbackSupportEnabled(this.f28706b);
        newBuilder.f28710c = this.f28707c;
        return newBuilder;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f28705a);
        return C.u(new StringBuilder(valueOf.length() + 31), "ApiMetadata(complianceOptions=", valueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.f28707c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 1, this.f28705a, i10);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f28706b ? 1 : 0);
        f.W0(V0, parcel);
    }
}

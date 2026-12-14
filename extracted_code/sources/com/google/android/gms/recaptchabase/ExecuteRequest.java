package com.google.android.gms.recaptchabase;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class ExecuteRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ExecuteRequest> CREATOR = new x1(2);

    /* renamed from: a, reason: collision with root package name */
    public String f30889a;

    /* renamed from: b, reason: collision with root package name */
    public String f30890b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExecuteRequest) {
            ExecuteRequest executeRequest = (ExecuteRequest) obj;
            if (Objects.equal(this.f30889a, executeRequest.f30889a) && Objects.equal(this.f30890b, executeRequest.f30890b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30889a, this.f30890b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f30889a, false);
        f.P0(parcel, 2, this.f30890b, false);
        f.W0(V0, parcel);
    }
}

package com.google.android.gms.recaptchabase;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class ExecuteResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ExecuteResult> CREATOR = new x1(3);

    /* renamed from: a, reason: collision with root package name */
    public String f30891a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExecuteResult) {
            return Objects.equal(this.f30891a, ((ExecuteResult) obj).f30891a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30891a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f30891a, false);
        f.W0(V0, parcel);
    }
}

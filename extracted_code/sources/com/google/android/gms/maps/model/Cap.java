package com.google.android.gms.maps.model;

import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import lc.C4151b;
import za.f;

/* loaded from: classes3.dex */
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new C3546a(15);

    /* renamed from: a, reason: collision with root package name */
    public final int f30695a;

    /* renamed from: b, reason: collision with root package name */
    public final C4151b f30696b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f30697c;

    public Cap(int i10, C4151b c4151b, Float f6) {
        boolean z5 = f6 != null && f6.floatValue() > BitmapDescriptorFactory.HUE_RED;
        if (i10 == 3) {
            r0 = c4151b != null && z5;
            i10 = 3;
        }
        Preconditions.checkArgument(r0, "Invalid Cap: type=" + i10 + " bitmapDescriptor=" + c4151b + " bitmapRefWidth=" + f6);
        this.f30695a = i10;
        this.f30696b = c4151b;
        this.f30697c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f30695a == cap.f30695a && Objects.equal(this.f30696b, cap.f30696b) && Objects.equal(this.f30697c, cap.f30697c);
    }

    public final Cap f() {
        int i10 = this.f30695a;
        if (i10 == 0) {
            return new ButtCap();
        }
        if (i10 == 1) {
            return new SquareCap();
        }
        if (i10 == 2) {
            return new RoundCap();
        }
        if (i10 != 3) {
            Log.w("Cap", "Unknown Cap type: " + i10);
            return this;
        }
        C4151b c4151b = this.f30696b;
        Preconditions.checkState(c4151b != null, "bitmapDescriptor must not be null");
        Float f6 = this.f30697c;
        Preconditions.checkState(f6 != null, "bitmapRefWidth must not be null");
        return new CustomCap(c4151b, f6.floatValue());
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f30695a), this.f30696b, this.f30697c);
    }

    public String toString() {
        return C.k(this.f30695a, "]", new StringBuilder("[Cap: type="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30695a);
        C4151b c4151b = this.f30696b;
        f.J0(parcel, 3, c4151b == null ? null : c4151b.f51365a.asBinder());
        f.I0(parcel, 4, this.f30697c);
        f.W0(V0, parcel);
    }
}

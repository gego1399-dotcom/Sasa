package com.google.android.gms.wallet.button;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import o2.C4479d;
import za.f;

/* loaded from: classes3.dex */
public final class ButtonOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ButtonOptions> CREATOR = new x1(28);

    /* renamed from: a, reason: collision with root package name */
    public int f31019a;

    /* renamed from: b, reason: collision with root package name */
    public int f31020b;

    /* renamed from: c, reason: collision with root package name */
    public int f31021c;

    /* renamed from: d, reason: collision with root package name */
    public String f31022d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f31023e = false;

    private ButtonOptions() {
    }

    public static C4479d f() {
        return new C4479d(21, new ButtonOptions());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ButtonOptions) {
            ButtonOptions buttonOptions = (ButtonOptions) obj;
            if (Objects.equal(Integer.valueOf(this.f31019a), Integer.valueOf(buttonOptions.f31019a)) && Objects.equal(Integer.valueOf(this.f31020b), Integer.valueOf(buttonOptions.f31020b)) && Objects.equal(Integer.valueOf(this.f31021c), Integer.valueOf(buttonOptions.f31021c)) && Objects.equal(this.f31022d, buttonOptions.f31022d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f31019a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        int i11 = this.f31019a;
        f.U0(parcel, 1, 4);
        parcel.writeInt(i11);
        int i12 = this.f31020b;
        f.U0(parcel, 2, 4);
        parcel.writeInt(i12);
        int i13 = this.f31021c;
        f.U0(parcel, 3, 4);
        parcel.writeInt(i13);
        f.P0(parcel, 4, this.f31022d, false);
        f.W0(V0, parcel);
    }
}
